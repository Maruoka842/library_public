package library.util.graph.tree;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.junit.jupiter.api.Test;

import library.util.collections.IntArrayList;
import library.util.graph.tree.MaxDynamicLaminarMatroid.BasisChange;

public class DynamicLaminarMatroidBasisTest {

	private static final class NaiveLaminarOracle {
		private final Tree tree;
		private final int[] capacities;
		private final Map<Integer, int[]> elemInfo = new HashMap<>(); // id -> [constraintNode]
		private final Map<Integer, Long> elemWeight = new HashMap<>();
		private final Map<Integer, Long> elemSeq = new HashMap<>();
		private long nextSeq = 0;

		NaiveLaminarOracle(Tree tree, int[] cap) {
			this.tree = tree;
			this.capacities = cap.clone();
		}

		void insert(int id, int constraintNode, long weight) {
			elemInfo.put(id, new int[] { constraintNode });
			elemWeight.put(id, weight);
			elemSeq.put(id, nextSeq++);
		}

		void delete(int id) {
			elemInfo.remove(id);
			elemWeight.remove(id);
			elemSeq.remove(id);
		}

		Set<Integer> computeBasis() {
			List<Integer> all = new ArrayList<>(elemInfo.keySet());
			all.sort(Comparator
					.<Integer>comparingLong(elemWeight::get).reversed()
					.thenComparingLong(elemSeq::get));

			int[] rem = capacities.clone();
			Set<Integer> basis = new HashSet<>();
			int root = tree.root();
			for (int id : all) {
				int v = elemInfo.get(id)[0];
				boolean ok = true;
				int cur = v;
				while (true) {
					if (rem[cur] <= 0) {
						ok = false;
						break;
					}
					if (cur == root) break;
					cur = tree.parent(cur);
				}
				if (ok) {
					basis.add(id);
					cur = v;
					while (true) {
						rem[cur]--;
						if (cur == root) break;
						cur = tree.parent(cur);
					}
				}
			}
			return basis;
		}
	}

	private static void assertMatchesOracle(MaxDynamicLaminarMatroid ds, NaiveLaminarOracle oracle) {
		Set<Integer> expected = oracle.computeBasis();
		IntArrayList actualList = ds.queryBasis();
		Set<Integer> actual = new HashSet<>();
		for (int i = 0; i < actualList.size(); i++) {
			int id = actualList.get(i);
			assertTrue(actual.add(id), "duplicate element in basis: " + id);
			assertTrue(ds.inBasis(id));
			assertTrue(ds.contains(id));
		}
		assertEquals(expected, actual);
		assertEquals(expected.size(), ds.basisSize());
		assertEquals(oracle.elemInfo.size(), ds.elementCount());

		long expectedWeight = 0;
		for (int id : expected) {
			expectedWeight += oracle.elemWeight.get(id);
		}
		assertEquals(expectedWeight, ds.basisWeight());
	}

	@Test
	public void testUniformMatroidSingleNode() {
		Tree tree = new Tree(1);
		tree.rooted(0);
		MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(tree, new int[] { 2 });

		assertEquals(new BasisChange(0, -1), ds.insert(0, 0, 10));
		assertEquals(new BasisChange(1, -1), ds.insert(1, 0, 20));
		// Tie with 0 (weight 10): older wins, so no change
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.insert(2, 0, 10));
		// Replace 0 (weight 10) with 3 (weight 15)
		assertEquals(new BasisChange(3, 0), ds.insert(3, 0, 15));
		assertEquals(35, ds.basisWeight());
		assertFalse(ds.inBasis(0));
		assertTrue(ds.inBasis(1));
		assertFalse(ds.inBasis(2));
		assertTrue(ds.inBasis(3));

		// Delete 1 (in basis): replaced by 0 (older among {0, 2} with weight 10)
		assertEquals(new BasisChange(0, 1), ds.delete(1));
		assertEquals(25, ds.basisWeight());
		assertTrue(ds.inBasis(0));
		assertTrue(ds.inBasis(3));

		// Delete 2 (not in basis)
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.delete(2));
		assertEquals(25, ds.basisWeight());
	}

	@Test
	public void testDeleteEscapesLowestTightConstraint() {
		// Root 0 (C=2), children 1 (C=1) and 2 (C=1)
		// Elements: u=0 at 1 (w=10), e1=1 at 1 (w=1), e2=2 at 2 (w=12), e4=3 at 0 (w=9)
		// Basis before delete(0): {0, 2} (weight 22).
		// On delete(0), lowest tight constraint of 0 was node 1,
		// but optimal replacement is e4=3 (w=9) under root 0, NOT e1=1 (w=1) under node 1.
		Tree tree = new Tree(3);
		tree.addEdge(0, 1);
		tree.addEdge(0, 2);
		tree.rooted(0);
		MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(tree, new int[] { 2, 1, 1 });

		assertEquals(new BasisChange(0, -1), ds.insert(0, 1, 10));
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.insert(1, 1, 1));
		assertEquals(new BasisChange(2, -1), ds.insert(2, 2, 12));
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.insert(3, 0, 9));
		assertEquals(22, ds.basisWeight());

		BasisChange ch = ds.delete(0);
		assertEquals(new BasisChange(3, 0), ch);
		assertEquals(21, ds.basisWeight());
		assertTrue(ds.inBasis(2));
		assertTrue(ds.inBasis(3));
		assertFalse(ds.inBasis(1));
	}

	@Test
	public void testZeroAndExtremeCapacitiesAndWeights() {
		Tree tree = new Tree(3);
		tree.addEdge(0, 1);
		tree.addEdge(0, 2);
		tree.rooted(0);
		MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(tree,
				new int[] { Integer.MAX_VALUE, 0, 2 });

		// Node 1 has capacity 0: nothing under 1 can enter basis
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.insert(0, 1, Long.MAX_VALUE));
		assertFalse(ds.inBasis(0));
		assertEquals(0, ds.basisSize());

		// Negative weights can still enter basis (basis = maximal independent set)
		assertEquals(new BasisChange(1, -1), ds.insert(1, 2, Long.MIN_VALUE));
		assertEquals(new BasisChange(2, -1), ds.insert(2, 2, -10));
		assertEquals(2, ds.basisSize());
		assertTrue(ds.inBasis(1));
		assertTrue(ds.inBasis(2));

		// Replace Long.MIN_VALUE with -100
		assertEquals(new BasisChange(3, 1), ds.insert(3, 2, -100));
		assertEquals(-110, ds.basisWeight());

		// Delete 0 (not in basis)
		assertEquals(MaxDynamicLaminarMatroid.NO_CHANGE, ds.delete(0));
		// Delete 2 (in basis), replaced by 1 (Long.MIN_VALUE)
		assertEquals(new BasisChange(1, 2), ds.delete(2));
		assertTrue(ds.inBasis(1));
		assertTrue(ds.inBasis(3));
	}

	@Test
	public void testReinsertDeletedElementIdAndValidation() {
		Tree unrooted = new Tree(2);
		unrooted.addEdge(0, 1);
		assertThrows(IllegalArgumentException.class,
				() -> new MaxDynamicLaminarMatroid(unrooted, new int[] { 1, 1 }));

		Tree tree = new Tree(2);
		tree.addEdge(0, 1);
		tree.rooted(0);
		assertThrows(IllegalArgumentException.class,
				() -> new MaxDynamicLaminarMatroid(tree, new int[] { 1, -1 }));

		MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(tree, new int[] { 2, 1 });
		assertThrows(IllegalArgumentException.class, () -> ds.insert(-1, 0, 5));
		assertThrows(IllegalArgumentException.class, () -> ds.insert(0, 2, 5));

		ds.insert(10, 1, 50);
		assertThrows(IllegalArgumentException.class, () -> ds.insert(10, 1, 60));
		ds.delete(10);
		assertFalse(ds.contains(10));
		assertThrows(IllegalArgumentException.class, () -> ds.delete(10));

		// Re-insert with same ID 10
		assertEquals(new BasisChange(10, -1), ds.insert(10, 1, 30));
		assertTrue(ds.contains(10));
		assertTrue(ds.inBasis(10));
		assertEquals(30, ds.basisWeight());
	}

	@Test
	public void testRandomizedAgainstNaiveOracle() {
		Random rng = new Random(20261205L);
		for (int trial = 0; trial < 80; trial++) {
			int n = 1 + rng.nextInt(25);
			Tree tree;
			if (trial % 4 == 0) {
				tree = Tree.path(n);
			} else if (trial % 4 == 1) {
				tree = Tree.star(n);
			} else {
				tree = Tree.randomTree(n);
			}
			tree.rooted(rng.nextInt(n));

			int[] cap = new int[n];
			for (int i = 0; i < n; i++) {
				int r = rng.nextInt(10);
				if (r == 0) cap[i] = 0;
				else if (r <= 3) cap[i] = 1 + rng.nextInt(3);
				else cap[i] = 1 + rng.nextInt(10);
			}

			MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(tree, cap);
			NaiveLaminarOracle oracle = new NaiveLaminarOracle(tree, cap);

			List<Integer> active = new ArrayList<>();
			int nextId = 0;
			int ops = 250;
			for (int op = 0; op < ops; op++) {
				boolean doInsert = active.isEmpty() || rng.nextInt(10) < 6;
				if (doInsert) {
					int id = nextId++;
					int node = rng.nextInt(n);
					long w = rng.nextInt(30) - 5; // includes negative, zero, and duplicate weights
					Set<Integer> prevBasis = oracle.computeBasis();
					BasisChange ch = ds.insert(id, node, w);
					oracle.insert(id, node, w);
					Set<Integer> nextBasis = oracle.computeBasis();

					verifyChange(prevBasis, nextBasis, ch);
					assertMatchesOracle(ds, oracle);
					active.add(id);
				} else {
					int idx = rng.nextInt(active.size());
					int id = active.remove(idx);
					Set<Integer> prevBasis = oracle.computeBasis();
					BasisChange ch = ds.delete(id);
					oracle.delete(id);
					Set<Integer> nextBasis = oracle.computeBasis();

					verifyChange(prevBasis, nextBasis, ch);
					assertMatchesOracle(ds, oracle);
				}
			}
		}
	}

	@Test
	public void testDeepPathNoStackOverflow() {
		int n = 50_000;
		Tree path = Tree.path(n);
		path.rooted(0);
		int[] cap = new int[n];
		Arrays.fill(cap, 2);
		cap[0] = 3;
		MaxDynamicLaminarMatroid ds = new MaxDynamicLaminarMatroid(path, cap);

		assertEquals(new BasisChange(0, -1), ds.insert(0, n - 1, 10));
		assertEquals(new BasisChange(1, -1), ds.insert(1, n - 1, 20));
		assertEquals(new BasisChange(2, 0), ds.insert(2, n - 2, 30));
		assertEquals(new BasisChange(3, -1), ds.insert(3, 0, 5));
		assertEquals(55, ds.basisWeight());
		assertEquals(new BasisChange(0, 2), ds.delete(2));
		assertEquals(35, ds.basisWeight());
	}

	private static void verifyChange(Set<Integer> prevBasis, Set<Integer> nextBasis, BasisChange ch) {
		Set<Integer> simulated = new HashSet<>(prevBasis);
		if (ch.removed() != -1) {
			assertTrue(simulated.remove(ch.removed()), "removed element was not in prevBasis: " + ch);
		}
		if (ch.added() != -1) {
			assertTrue(simulated.add(ch.added()), "added element was already in basis: " + ch);
		}
		assertEquals(nextBasis, simulated, "BasisChange mismatch: " + ch);
	}
}
