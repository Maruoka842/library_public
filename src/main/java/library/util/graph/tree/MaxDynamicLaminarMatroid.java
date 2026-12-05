package library.util.graph.tree;

import java.util.Arrays;

import library.util.collections.IntArrayList;

/**
 * 根付き木 T 上のラミナーマトロイド M = (E, I) において、要素の動的な追加・削除に対して
 * 重み最大の基 B ∈ I を維持するデータ構造。
 *
 * <p>T の各頂点 v ∈ V(T) は容量 C_v ≥ 0 を持ち、部分木 S_v 内の要素 e ∈ E に対して
 * |B ∩ S_v| ≤ C_v を満たす独立集合 B ⊆ E のうち、重み和 Σ_(e ∈ B) w_e を最大化する基を保持する。
 * 等しい重みの要素間のタイブレークは追加順（先に追加された要素を優先）により一意に定める。</p>
 */
public class MaxDynamicLaminarMatroid {
	//https://atcoder.jp/contests/abc363/submissions/81258093
	/** 無効なノード番号を表す定数。 */
	private static final int NIL = -1;

	/**
	 * 基の変更結果を表すレコード。
	 *
	 * @param added 基に新たに追加された要素の ID（追加がない場合は -1）
	 * @param removed 基から削除された要素の ID（削除がない場合は -1）
	 */
	public record BasisChange(int added, int removed) {
		/**
		 * 基が変化したかどうかを返す。
		 * 計算量: O(1)
		 *
		 * @return added != -1 または removed != -1 ならば true
		 */
		// 未テスト
		public boolean isChanged() {
			return added != -1 || removed != -1;
		}
	}

	/** 基に変化がなかったことを表す定数。 */
	public static final BasisChange NO_CHANGE = new BasisChange(-1, -1);

	/** 制約木 T の頂点数。 */
	private final int numConstraints;

	/** 制約木 T の根の頂点番号。 */
	private final int root;

	/** 各ノードの親ポインタ（NIL は根）。 */
	private int[] parent;

	/** 各ノードの左の子ポインタ。 */
	private int[] left;

	/** 各ノードの右の子ポインタ。 */
	private int[] right;

	/** 各頂点の非優先子群を管理する木構造の根ポインタ。 */
	private int[] rake;

	/** 内部補助ノードであるかどうかを表すフラグ。 */
	private boolean[] isRake;

	/** 要素を表す葉ノードであるかどうかを表すフラグ。 */
	private boolean[] isLeaf;

	/** 現在の基 B に含まれる葉ノードであるかどうかを表すフラグ。 */
	private boolean[] inBasis;

	/** 各頂点の残余容量 c_v = C_v - |B ∩ S_v|。 */
	private long[] c;

	/** 遅延伝播用の残余容量増減値。 */
	private long[] lazy;

	/** 各部分構造における残余容量の最小値。 */
	private long[] minC;

	/** 最小残余容量を達成する最も深い頂点。 */
	private int[] deepestMinNode;

	/** 最小残余容量が 0 となった場合に到達可能な最大重み葉ノード。 */
	private int[] maxE0;

	/** 経路上の制約を無視したとき到達可能な最大重み葉ノード。 */
	private int[] maxE1;

	/** 部分木内の基 B に属する最小重み葉ノード。 */
	private int[] minE;

	/** 葉ノードの重み。 */
	private long[] weight;

	/** 葉ノードの追加順序番号（タイブレーク用）。 */
	private long[] seq;

	/** ノード番号から要素 ID への対応配列。 */
	private int[] nodeToElem;

	/** 現在の基における葉ノード番号の位置（基に含まれない場合は -1）。 */
	private int[] posInBasis;

	/** 要素 ID からノード番号への対応配列（存在しない場合は -1）。 */
	private int[] elemToNode;

	/** 確保済みノード配列の容量。 */
	private int nodeCap;

	/** 次に新規割り当てするノード番号。 */
	private int nodeCount;

	/** 再利用可能な解放済みノード番号のスタック。 */
	private int[] freeStack;

	/** freeStack の現在の要素数。 */
	private int freeTop;

	/** 次に割り当てる追加順序番号。 */
	private long nextSeq;

	/** 現在マトロイドに存在する有効な要素数。 */
	private int activeElementCount;

	/** 現在の基 B に含まれる葉ノード番号の配列。 */
	private int[] basisNodes;

	/** 現在の基 B の要素数 |B|。 */
	private int basisSize;

	/** 現在の基 B に含まれる要素の重みの総和。 */
	private long basisWeight;

	/** 遅延伝播の反復走査用スタック。 */
	private int[] pushStack;

	/**
	 * 根付き制約木 tree と各頂点の容量配列 capacities から空のラミナーマトロイドを構築する。
	 * tree の各頂点 0, ..., N - 1 が部分木容量制約 C_v = capacities[v] を表し、初期の台集合は空集合である。
	 * 計算量: O(N)（N = tree.N）
	 *
	 * @param tree 制約構造を表す根付き木（tree.isRooted() == true, tree.N >= 1）
	 * @param capacities 各頂点の非負容量配列（capacities.length == tree.N, capacities[v] >= 0）
	 * @throws IllegalArgumentException tree が根付きでない、頂点数が 0 以下、または容量が不正な場合
	 */
	// 未テスト
	public MaxDynamicLaminarMatroid(Tree tree, int[] capacities) {
		if (tree == null || capacities == null) {
			throw new IllegalArgumentException("tree and capacities must not be null");
		}
		if (!tree.isRooted()) {
			throw new IllegalArgumentException("tree must be rooted");
		}
		if (tree.N <= 0 || capacities.length != tree.N) {
			throw new IllegalArgumentException("invalid tree size or capacities length");
		}
		for (int i = 0; i < tree.N; i++) {
			if (capacities[i] < 0) {
				throw new IllegalArgumentException("capacity must be non-negative: " + capacities[i]);
			}
		}

		this.numConstraints = tree.N;
		this.root = tree.root();
		this.nodeCap = Math.max(16, 2 * numConstraints + 16);
		this.nodeCount = numConstraints;

		this.parent = new int[nodeCap];
		this.left = new int[nodeCap];
		this.right = new int[nodeCap];
		this.rake = new int[nodeCap];
		this.isRake = new boolean[nodeCap];
		this.isLeaf = new boolean[nodeCap];
		this.inBasis = new boolean[nodeCap];
		this.c = new long[nodeCap];
		this.lazy = new long[nodeCap];
		this.minC = new long[nodeCap];
		this.deepestMinNode = new int[nodeCap];
		this.maxE0 = new int[nodeCap];
		this.maxE1 = new int[nodeCap];
		this.minE = new int[nodeCap];
		this.weight = new long[nodeCap];
		this.seq = new long[nodeCap];
		this.nodeToElem = new int[nodeCap];
		this.posInBasis = new int[nodeCap];

		Arrays.fill(parent, NIL);
		Arrays.fill(left, NIL);
		Arrays.fill(right, NIL);
		Arrays.fill(rake, NIL);
		Arrays.fill(deepestMinNode, NIL);
		Arrays.fill(maxE0, NIL);
		Arrays.fill(maxE1, NIL);
		Arrays.fill(minE, NIL);
		Arrays.fill(nodeToElem, -1);
		Arrays.fill(posInBasis, -1);

		this.elemToNode = new int[Math.max(16, numConstraints)];
		Arrays.fill(elemToNode, -1);
		this.freeStack = new int[16];
		this.basisNodes = new int[16];
		this.pushStack = new int[nodeCap];

		for (int i = 0; i < numConstraints; i++) {
			c[i] = capacities[i];
			minC[i] = capacities[i];
			deepestMinNode[i] = i;
		}

		int[] order = tree.bfsOrder();
		for (int idx = order.length - 1; idx >= 0; idx--) {
			int v = order[idx];
			IntArrayList chs = tree.childs[v];
			if (!chs.isEmpty()) {
				int r = buildBalancedRake(chs, 0, chs.size());
				rake[v] = r;
				parent[r] = v;
			}
			updateCompress(v);
		}
	}

	/**
	 * 要素 elementId を重み weight で制約木頂点 constraintNode の直下に挿入し、最大重み基を更新する。
	 * 計算量: O(log(N + M)) ならし（N は制約頂点数、M は有効要素数）
	 *
	 * @param elementId 挿入する要素の ID（elementId >= 0、未登録であること）
	 * @param constraintNode 親となる制約木の頂点番号（0 <= constraintNode < N）
	 * @param weight 要素の重み
	 * @return 基の変化を表す BasisChange
	 * @throws IllegalArgumentException 引数が不正または elementId が既に登録されている場合
	 */
	// 未テスト
	public BasisChange insert(int elementId, int constraintNode, long weight) {
		if (elementId < 0) {
			throw new IllegalArgumentException("elementId must be non-negative: " + elementId);
		}
		if (constraintNode < 0 || constraintNode >= numConstraints) {
			throw new IllegalArgumentException("invalid constraintNode: " + constraintNode);
		}
		if (contains(elementId)) {
			throw new IllegalArgumentException("elementId already exists: " + elementId);
		}
		ensureElemCapacity(elementId);

		expose(constraintNode);
		long minCap = minC[constraintNode];

		if (minCap > 0) {
			int u = allocLeafNode(elementId, weight, true);
			right[constraintNode] = u;
			parent[u] = constraintNode;
			updateCompress(constraintNode);
			applyDelta(constraintNode, -1);
			addBasisRecord(u);
			return new BasisChange(elementId, -1);
		}

		int tightNode = deepestMinNode[constraintNode];
		int minNode = queryMinNode(tightNode);
		if (minNode != NIL && weight > this.weight[minNode]) {
			int removedElem = nodeToElem[minNode];
			removeFromBasis(minNode);

			int u = allocLeafNode(elementId, weight, true);
			expose(constraintNode);
			right[constraintNode] = u;
			parent[u] = constraintNode;
			updateCompress(constraintNode);
			applyDelta(constraintNode, -1);
			addBasisRecord(u);
			return new BasisChange(elementId, removedElem);
		}

		int u = allocLeafNode(elementId, weight, false);
		expose(constraintNode);
		right[constraintNode] = u;
		parent[u] = constraintNode;
		updateCompress(constraintNode);
		return NO_CHANGE;
	}

	/**
	 * 要素 elementId を削除し、最大重み基を更新する。
	 * 計算量: O(log(N + M)) ならし（N は制約頂点数、M は有効要素数）
	 *
	 * @param elementId 削除する有効な要素の ID
	 * @return 基の変化を表す BasisChange
	 * @throws IllegalArgumentException elementId が存在しない場合
	 */
	// 未テスト
	public BasisChange delete(int elementId) {
		if (!contains(elementId)) {
			throw new IllegalArgumentException("elementId does not exist: " + elementId);
		}
		int u = elemToNode[elementId];
		boolean wasInBasis = inBasis[u];

		expose(u);
		int l = left[u];
		if (l != NIL) {
			parent[l] = NIL;
			left[u] = NIL;
		}
		if (wasInBasis) {
			if (l != NIL) {
				applyDelta(l, 1);
			}
			removeBasisRecord(u);
		}
		freeLeafNode(u, elementId);

		if (!wasInBasis) {
			return NO_CHANGE;
		}

		int replacement = queryMaxRootNode();
		if (replacement != NIL) {
			addToBasis(replacement);
			return new BasisChange(nodeToElem[replacement], elementId);
		}
		return new BasisChange(-1, elementId);
	}

	/**
	 * 現在の最大重み基 B に含まれる要素 ID のリストを返す。
	 * 計算量: O(|B|)
	 *
	 * @return 基 B に含まれる要素 ID のリスト
	 */
	// 未テスト
	public IntArrayList queryBasis() {
		IntArrayList res = new IntArrayList(basisSize);
		for (int i = 0; i < basisSize; i++) {
			res.add(nodeToElem[basisNodes[i]]);
		}
		return res;
	}

	/**
	 * 要素 elementId が現在マトロイド内に存在するかを返す。
	 * 計算量: O(1)
	 *
	 * @param elementId 要素 ID
	 * @return 存在するならば true
	 */
	// 未テスト
	public boolean contains(int elementId) {
		return elementId >= 0 && elementId < elemToNode.length && elemToNode[elementId] != NIL;
	}

	/**
	 * 要素 elementId が現在の基 B に含まれるかを返す。
	 * 計算量: O(1)
	 *
	 * @param elementId 要素 ID
	 * @return elementId ∈ B ならば true
	 */
	// 未テスト
	public boolean inBasis(int elementId) {
		if (!contains(elementId)) return false;
		return inBasis[elemToNode[elementId]];
	}

	/**
	 * 現在の基 B に含まれる要素の重みの総和を返す。
	 * 計算量: O(1)
	 *
	 * @return Σ_(e ∈ B) w_e
	 */
	// 未テスト
	public long basisWeight() {
		return basisWeight;
	}

	/**
	 * 現在の基 B の要素数 |B| を返す。
	 * 計算量: O(1)
	 *
	 * @return |B|
	 */
	// 未テスト
	public int basisSize() {
		return basisSize;
	}

	/**
	 * 現在マトロイドに存在する有効な要素数を返す。
	 * 計算量: O(1)
	 *
	 * @return 有効要素数
	 */
	// 未テスト
	public int elementCount() {
		return activeElementCount;
	}

	/**
	 * chs[l, r) のノード群をバランスした二分木として組み立て、その根を返す。
	 * 計算量: O(r - l)
	 */
	// 未テスト
	private int buildBalancedRake(IntArrayList chs, int l, int r) {
		if (r - l == 1) {
			return chs.get(l);
		}
		int mid = (l + r) >>> 1;
		int lc = buildBalancedRake(chs, l, mid);
		int rc = buildBalancedRake(chs, mid, r);
		int m = allocRakeNode();
		left[m] = lc;
		right[m] = rc;
		parent[lc] = m;
		parent[rc] = m;
		updateRake(m);
		return m;
	}

	/**
	 * 頂点 y の部分木内の B に属する最小重み葉ノードを返す。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private int queryMinNode(int y) {
		expose(y);
		int ownMin = (isLeaf[y] && inBasis[y]) ? y : NIL;
		int rMin = (rake[y] != NIL) ? subMinE(rake[y]) : NIL;
		return betterMin(ownMin, rMin);
	}

	/**
	 * 根から到達可能な B に含まれない最大重み葉ノードを返す。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private int queryMaxRootNode() {
		expose(root);
		if (c[root] == 0) {
			return NIL;
		}
		int ownMax = (isLeaf[root] && !inBasis[root]) ? root : NIL;
		int rMax = (rake[root] != NIL) ? subMaxE(rake[root]) : NIL;
		return betterMax(ownMax, rMax);
	}

	/**
	 * 葉ノード u を基 B から取り除く。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void removeFromBasis(int u) {
		expose(u);
		inBasis[u] = false;
		updateCompress(u);
		applyDelta(u, 1);
		removeBasisRecord(u);
	}

	/**
	 * 葉ノード u を基 B に加える。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void addToBasis(int u) {
		expose(u);
		inBasis[u] = true;
		updateCompress(u);
		applyDelta(u, -1);
		addBasisRecord(u);
	}

	/**
	 * 基配列および重み和に葉ノード u を登録する。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void addBasisRecord(int u) {
		if (basisSize == basisNodes.length) {
			basisNodes = Arrays.copyOf(basisNodes, basisNodes.length << 1);
		}
		posInBasis[u] = basisSize;
		basisNodes[basisSize++] = u;
		basisWeight += weight[u];
	}

	/**
	 * 基配列および重み和から葉ノード u を除外する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void removeBasisRecord(int u) {
		int pos = posInBasis[u];
		int last = basisNodes[--basisSize];
		if (pos != basisSize) {
			basisNodes[pos] = last;
			posInBasis[last] = pos;
		}
		posInBasis[u] = -1;
		basisWeight -= weight[u];
	}

	/**
	 * 要素 ID 用の対応配列が必要なら拡張する。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void ensureElemCapacity(int elementId) {
		if (elementId >= elemToNode.length) {
			int oldLen = elemToNode.length;
			int newLen = oldLen;
			while (newLen <= elementId) {
				newLen <<= 1;
			}
			elemToNode = Arrays.copyOf(elemToNode, newLen);
			Arrays.fill(elemToNode, oldLen, newLen, NIL);
		}
	}

	/**
	 * 空きノード番号または新規ノード番号を取得する。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private int allocRawNode() {
		if (freeTop > 0) {
			return freeStack[--freeTop];
		}
		if (nodeCount == nodeCap) {
			growNodeArrays();
		}
		return nodeCount++;
	}

	/**
	 * 新しい葉ノードを割り当てて初期化する。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private int allocLeafNode(int elementId, long w, boolean inB) {
		int u = allocRawNode();
		parent[u] = NIL;
		left[u] = NIL;
		right[u] = NIL;
		rake[u] = NIL;
		isRake[u] = false;
		isLeaf[u] = true;
		inBasis[u] = inB;
		// addPathC で -1 される前は残余容量 1 として扱い、後から一括減算と整合させる
		c[u] = 1;
		lazy[u] = 0;
		weight[u] = w;
		seq[u] = nextSeq++;
		nodeToElem[u] = elementId;
		posInBasis[u] = -1;
		elemToNode[elementId] = u;
		activeElementCount++;
		updateCompress(u);
		return u;
	}

	/**
	 * 葉ノード u を解放して再利用スタックへ戻す。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void freeLeafNode(int u, int elementId) {
		elemToNode[elementId] = NIL;
		nodeToElem[u] = -1;
		isLeaf[u] = false;
		inBasis[u] = false;
		posInBasis[u] = -1;
		activeElementCount--;
		pushFreeNode(u);
	}

	/**
	 * 新しい内部補助ノードを割り当てる。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private int allocRakeNode() {
		int m = allocRawNode();
		parent[m] = NIL;
		left[m] = NIL;
		right[m] = NIL;
		rake[m] = NIL;
		isRake[m] = true;
		isLeaf[m] = false;
		inBasis[m] = false;
		return m;
	}

	/**
	 * 内部補助ノード m を解放して再利用スタックへ戻す。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void freeRakeNode(int m) {
		isRake[m] = false;
		left[m] = NIL;
		right[m] = NIL;
		parent[m] = NIL;
		pushFreeNode(m);
	}

	/**
	 * 解放済みノード番号をスタックに積む。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void pushFreeNode(int x) {
		if (freeTop == freeStack.length) {
			freeStack = Arrays.copyOf(freeStack, freeStack.length << 1);
		}
		freeStack[freeTop++] = x;
	}

	/**
	 * ノード配列群の容量を 2 倍に拡張する。
	 * 計算量: O(nodeCap)
	 */
	// 未テスト
	private void growNodeArrays() {
		int oldCap = nodeCap;
		int newCap = oldCap << 1;
		parent = Arrays.copyOf(parent, newCap);
		left = Arrays.copyOf(left, newCap);
		right = Arrays.copyOf(right, newCap);
		rake = Arrays.copyOf(rake, newCap);
		isRake = Arrays.copyOf(isRake, newCap);
		isLeaf = Arrays.copyOf(isLeaf, newCap);
		inBasis = Arrays.copyOf(inBasis, newCap);
		c = Arrays.copyOf(c, newCap);
		lazy = Arrays.copyOf(lazy, newCap);
		minC = Arrays.copyOf(minC, newCap);
		deepestMinNode = Arrays.copyOf(deepestMinNode, newCap);
		maxE0 = Arrays.copyOf(maxE0, newCap);
		maxE1 = Arrays.copyOf(maxE1, newCap);
		minE = Arrays.copyOf(minE, newCap);
		weight = Arrays.copyOf(weight, newCap);
		seq = Arrays.copyOf(seq, newCap);
		nodeToElem = Arrays.copyOf(nodeToElem, newCap);
		posInBasis = Arrays.copyOf(posInBasis, newCap);

		Arrays.fill(parent, oldCap, newCap, NIL);
		Arrays.fill(left, oldCap, newCap, NIL);
		Arrays.fill(right, oldCap, newCap, NIL);
		Arrays.fill(rake, oldCap, newCap, NIL);
		Arrays.fill(deepestMinNode, oldCap, newCap, NIL);
		Arrays.fill(maxE0, oldCap, newCap, NIL);
		Arrays.fill(maxE1, oldCap, newCap, NIL);
		Arrays.fill(minE, oldCap, newCap, NIL);
		Arrays.fill(nodeToElem, oldCap, newCap, -1);
		Arrays.fill(posInBasis, oldCap, newCap, -1);
		pushStack = new int[newCap];
		nodeCap = newCap;
	}

	/**
	 * 2 つの葉ノード a, b を重み降順・追加順昇順で比較する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private int compareLeaves(int a, int b) {
		int cmp = Long.compare(weight[a], weight[b]);
		if (cmp != 0) return cmp;
		return Long.compare(seq[b], seq[a]);
	}

	/**
	 * a, b のうち大きい方（優先度が高い方）の葉ノードを返す。
	 * 計算量: O(1)
	 */
	// 未テスト
	private int betterMax(int a, int b) {
		if (a == NIL) return b;
		if (b == NIL) return a;
		return compareLeaves(a, b) > 0 ? a : b;
	}

	/**
	 * a, b のうち小さい方（優先度が低い方）の葉ノードを返す。
	 * 計算量: O(1)
	 */
	// 未テスト
	private int betterMin(int a, int b) {
		if (a == NIL) return b;
		if (b == NIL) return a;
		return compareLeaves(a, b) < 0 ? a : b;
	}

	/**
	 * 部分木 root の基 B に属する最小重み葉ノードを返す。
	 * 計算量: O(1)
	 */
	// 未テスト
	private int subMinE(int node) {
		return minE[node];
	}

	/**
	 * 部分木 root において部分木根から到達可能な最大重み葉ノードを返す。
	 * 計算量: O(1)
	 */
	// 未テスト
	private int subMaxE(int node) {
		if (isRake[node]) {
			return maxE1[node];
		}
		return minC[node] == 0 ? maxE0[node] : maxE1[node];
	}

	/**
	 * パスノード x の集約値を更新する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void updateCompress(int t) {
		int ownMin = (isLeaf[t] && inBasis[t]) ? t : NIL;
		int ownMax = (isLeaf[t] && !inBasis[t]) ? t : NIL;
		int rMin = (rake[t] != NIL) ? subMinE(rake[t]) : NIL;
		int rMax = (rake[t] != NIL) ? subMaxE(rake[t]) : NIL;
		int starMin = betterMin(ownMin, rMin);
		int starMax = betterMax(ownMax, rMax);

		int l = left[t];
		int r = right[t];

		int totalMin = starMin;
		if (l != NIL) totalMin = betterMin(totalMin, minE[l]);
		if (r != NIL) totalMin = betterMin(totalMin, minE[r]);
		minE[t] = totalMin;

		int totalMax1 = starMax;
		if (l != NIL) totalMax1 = betterMax(totalMax1, maxE1[l]);
		if (r != NIL) totalMax1 = betterMax(totalMax1, maxE1[r]);
		maxE1[t] = totalMax1;

		long m = c[t];
		if (l != NIL && minC[l] < m) m = minC[l];
		if (r != NIL && minC[r] < m) m = minC[r];
		minC[t] = m;

		if (r != NIL && minC[r] == m) {
			deepestMinNode[t] = deepestMinNode[r];
		} else if (c[t] == m) {
			deepestMinNode[t] = t;
		} else {
			deepestMinNode[t] = deepestMinNode[l];
		}

		if (l != NIL && minC[l] == m) {
			maxE0[t] = maxE0[l];
		} else if (c[t] == m) {
			maxE0[t] = (l != NIL) ? maxE1[l] : NIL;
		} else {
			int best = (l != NIL) ? maxE1[l] : NIL;
			best = betterMax(best, starMax);
			best = betterMax(best, maxE0[r]);
			maxE0[t] = best;
		}
	}

	/**
	 * 補助ノード m の集約値を更新する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void updateRake(int m) {
		int l = left[m];
		int r = right[m];
		minE[m] = betterMin(subMinE(l), subMinE(r));
		maxE1[m] = betterMax(subMaxE(l), subMaxE(r));
	}

	/**
	 * パスノード x の部分木全体に delta を加算する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void applyDelta(int x, long delta) {
		c[x] += delta;
		minC[x] += delta;
		lazy[x] += delta;
	}

	/**
	 * パスノード t の遅延値を子へ伝播する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void pushCompress(int t) {
		long d = lazy[t];
		if (d != 0) {
			if (left[t] != NIL) applyDelta(left[t], d);
			if (right[t] != NIL) applyDelta(right[t], d);
			lazy[t] = 0;
		}
	}

	/**
	 * パスノード t が属するパス木の根であるかを判定する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private boolean isCompressRoot(int t) {
		int p = parent[t];
		return p == NIL || isRake[p] || (left[p] != t && right[p] != t);
	}

	/**
	 * 補助ノード m が属する補助木の根であるかを判定する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private boolean isRakeRoot(int m) {
		return !isRake[parent[m]];
	}

	/**
	 * パスノード t の祖先から順に遅延値を伝播する。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void pushAllCompress(int t) {
		int top = 0;
		int cur = t;
		pushStack[top++] = cur;
		while (!isCompressRoot(cur)) {
			cur = parent[cur];
			pushStack[top++] = cur;
		}
		while (top > 0) {
			pushCompress(pushStack[--top]);
		}
	}

	/**
	 * パス木においてノード t を親と回転させる。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void rotateCompress(int t) {
		int p = parent[t];
		int g = parent[p];
		pushCompress(p);
		pushCompress(t);

		if (left[p] == t) {
			left[p] = right[t];
			if (right[t] != NIL) parent[right[t]] = p;
			right[t] = p;
		} else {
			right[p] = left[t];
			if (left[t] != NIL) parent[left[t]] = p;
			left[t] = p;
		}
		parent[p] = t;
		parent[t] = g;
		if (g != NIL) {
			if (isRake[g]) {
				if (left[g] == p) left[g] = t;
				else right[g] = t;
			} else {
				if (left[g] == p) left[g] = t;
				else if (right[g] == p) right[g] = t;
				else if (rake[g] == p) rake[g] = t;
			}
		}
		updateCompress(p);
		updateCompress(t);
	}

	/**
	 * パス木においてノード t を根まで引き上げる。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void splayCompress(int t) {
		pushAllCompress(t);
		while (!isCompressRoot(t)) {
			int p = parent[t];
			int g = parent[p];
			if (!isCompressRoot(p)) {
				if ((left[p] == t) == (left[g] == p)) {
					rotateCompress(p);
				} else {
					rotateCompress(t);
				}
			}
			rotateCompress(t);
		}
	}

	/**
	 * 補助木においてノード m を親と回転させる。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void rotateRake(int m) {
		int p = parent[m];
		int g = parent[p];
		if (left[p] == m) {
			left[p] = right[m];
			parent[right[m]] = p;
			right[m] = p;
		} else {
			right[p] = left[m];
			parent[left[m]] = p;
			left[m] = p;
		}
		parent[p] = m;
		parent[m] = g;
		if (isRake[g]) {
			if (left[g] == p) left[g] = m;
			else right[g] = m;
		} else {
			rake[g] = m;
		}
		updateRake(p);
		updateRake(m);
	}

	/**
	 * 補助ノード g を親 p と回転させる際に、子 curr が g から切り離されないよう外側の子へ配置する。
	 * 計算量: O(1)
	 */
	// 未テスト
	private void ensureOuterChild(int g, int p, int curr) {
		if ((left[p] == g) != (left[g] == curr)) {
			int tmp = left[g];
			left[g] = right[g];
			right[g] = tmp;
		}
	}

	/**
	 * 補助木においてノード m を根まで引き上げ、直接の子 curr を保持する。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void splayRake(int m, int curr) {
		while (!isRakeRoot(m)) {
			int p = parent[m];
			if (!isRakeRoot(p)) {
				int gp = parent[p];
				if ((left[p] == m) == (left[gp] == p)) {
					rotateRake(p);
					ensureOuterChild(m, parent[m], curr);
					rotateRake(m);
				} else {
					ensureOuterChild(m, p, curr);
					rotateRake(m);
					ensureOuterChild(m, parent[m], curr);
					rotateRake(m);
				}
			} else {
				ensureOuterChild(m, p, curr);
				rotateRake(m);
			}
		}
	}

	/**
	 * 頂点 v の補助木に部分木 childRoot を挿入する。
	 * 計算量: O(1) ならし
	 */
	// 未テスト
	private void insertIntoRake(int v, int childRoot) {
		if (rake[v] == NIL) {
			rake[v] = childRoot;
			parent[childRoot] = v;
		} else {
			int m = allocRakeNode();
			int oldRake = rake[v];
			left[m] = oldRake;
			right[m] = childRoot;
			parent[oldRake] = m;
			parent[childRoot] = m;
			parent[m] = v;
			rake[v] = m;
			updateRake(m);
		}
	}

	/**
	 * 根から頂点 u までのパスを優先パスとして露出し、u をその根とする。
	 * 計算量: O(log(N + M)) ならし
	 */
	// 未テスト
	private void expose(int u) {
		splayCompress(u);
		if (right[u] != NIL) {
			int oldR = right[u];
			right[u] = NIL;
			insertIntoRake(u, oldR);
			updateCompress(u);
		}
		int curr = u;
		while (parent[curr] != NIL) {
			int g = parent[curr];
			int v;
			if (!isRake[g]) {
				v = g;
				splayCompress(v);
				int oldR = right[v];
				if (oldR != NIL) {
					rake[v] = oldR;
					parent[oldR] = v;
				} else {
					rake[v] = NIL;
				}
				right[v] = curr;
				parent[curr] = v;
				updateCompress(v);
			} else {
				splayRake(g, curr);
				v = parent[g];
				splayCompress(v);
				int oldR = right[v];
				if (oldR != NIL) {
					if (left[g] == curr) left[g] = oldR;
					else right[g] = oldR;
					parent[oldR] = g;
					updateRake(g);
				} else {
					int other = (left[g] == curr) ? right[g] : left[g];
					rake[v] = other;
					parent[other] = v;
					freeRakeNode(g);
				}
				right[v] = curr;
				parent[curr] = v;
				updateCompress(v);
			}
			curr = v;
		}
		splayCompress(u);
	}
}
