package library.util;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;

import org.junit.jupiter.api.Test;

public class LongIntervalSetWithAdjacentMergingTest {
	@Test
	public void testBoundariesAndMerging() {
		LongIntervalSetWithAdjacentMerging set = new LongIntervalSetWithAdjacentMerging(0, 10);
		set.add(2, 5);
		set.add(5, 8);
		assertIntervals(set, new long[][] {{2, 8}});
		set.remove(4, 6);
		assertIntervals(set, new long[][] {{2, 4}, {6, 8}});
		set.add(-5, 3);
		set.add(8, 20);
		assertIntervals(set, new long[][] {{0, 4}, {6, 10}});
		assertEquals(false, set.contains(-1));
		assertEquals(true, set.contains(0));
		assertEquals(false, set.contains(10));
		assertInterval(set.getTransient(1), 0, 4, true);
		assertInterval(set.getTransient(3), 0, 4, true);
		assertInterval(set.getTransient(5), 4, 6, false);
		assertInterval(set.getTransient(7), 6, 10, true);
		assertInterval(set.getTransient(9), 6, 10, true);
	}

	@Test
	public void testRandomOperations() {
		LongIntervalSetWithAdjacentMerging set = new LongIntervalSetWithAdjacentMerging(-30, 31);
		TreeSet<Integer> expected = new TreeSet<>();
		Random random = new Random(1729);
		for (int i = 0; i < 10_000; i++) {
			int l = random.nextInt(81) - 40;
			int r = random.nextInt(81) - 40;
			if (l > r) { int t = l; l = r; r = t; }
			if (random.nextBoolean()) {
				set.add(l, r);
				for (int x = Math.max(l, -30); x < Math.min(r, 31); x++) expected.add(x);
			} else {
				set.remove(l, r);
				for (int x = l; x < r; x++) expected.remove(x);
			}
			for (int x = -32; x <= 32; x++) assertEquals(expected.contains(x), set.contains(x), "x=" + x + ", step=" + i);
			assertMatches(expected, set.intervals());
		}
	}

	@Test
	public void testLongCoordinates() {
		LongIntervalSetWithAdjacentMerging set = new LongIntervalSetWithAdjacentMerging(-5_000_000_000L, 5_000_000_000L);
		set.add(-4_000_000_000L, -2_000_000_000L);
		set.add(-2_000_000_000L, 3_000_000_000L);
		assertEquals(1, set.intervalCount());
		assertArrayEquals(new long[] {-4_000_000_000L, 3_000_000_000L}, set.intervals().get(0));
		set.remove(-3_000_000_000L, 1_000_000_000L);
		assertArrayEquals(new long[] {-4_000_000_000L, -3_000_000_000L}, set.intervals().get(0));
		assertArrayEquals(new long[] {1_000_000_000L, 3_000_000_000L}, set.intervals().get(1));
	}

	private static void assertIntervals(LongIntervalSetWithAdjacentMerging set, long[][] expected) {
		List<long[]> actual = set.intervals();
		assertEquals(expected.length, actual.size());
		for (int i = 0; i < expected.length; i++) assertArrayEquals(expected[i], actual.get(i));
	}

	private static void assertInterval(LongIntervalSetWithAdjacentMerging.Interval actual,
			long l, long r, boolean covered) {
		assertEquals(l, actual.l);
		assertEquals(r, actual.r);
		assertEquals(covered, actual.x);
	}

	private static void assertMatches(TreeSet<Integer> expected, List<long[]> actual) {
		ArrayList<long[]> intervals = new ArrayList<>();
		if (!expected.isEmpty()) {
			int l = expected.first();
			int previous = l;
			for (int x : expected.tailSet(l, false)) {
				if (x != previous + 1) {
					intervals.add(new long[] {l, previous + 1});
					l = x;
				}
				previous = x;
			}
			intervals.add(new long[] {l, previous + 1});
		}
		assertEquals(intervals.size(), actual.size());
		for (int i = 0; i < intervals.size(); i++) assertArrayEquals(intervals.get(i), actual.get(i));
	}
}
