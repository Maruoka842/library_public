package library.util.collections;

import java.util.Random;

/** long キーと long 値をプリミティブ型のまま保持する順序付き TreapMap。 */
public class LongLongSplayMap {
	// ノードの優先度を生成する乱数源。
	private static final long NO_KEY = Long.MIN_VALUE;
	private Node root;
	// 昇順にノードを連結したリストの先頭ノード。
	private Node first;
	// splay 操作で用いるダミーノード。
	private final Node dummy = new Node();
	// 削除済みノードを右リンクで連結した再利用リストの先頭。
	private Node freeHead;
	private int size;

	/**
	 * treap のノード。返された参照はマップの変更後に無効となり、ノードは再利用される。
	 */
	public static final class Node {
		public long key;
		public long value;
		/** 昇順で直前のノード。 */
		public Node prev;
		/** 昇順で直後のノード。 */
		public Node next;
		private Node left;
		private Node right;

		private Node() {}

		private void reset(long key, long value) {
			this.key = key;
			this.value = value;
			prev = null;
			next = null;
			left = null;
			right = null;
		}
	}

	/** floorNode と higherNode の探索結果を保持する再利用可能な入れ物。 */
	public static final class Neighbors {
		/** key 以下の最大キーを持つノード。 */
		public Node floor;
		/** key より大きい最小キーを持つノード。 */
		public Node higher;
	}

	/**
	 * key を根に持ち上げる。
	 * @param key 探索キー
	 * @return 根ノード
	 * @complexity O(log N) amortized
	 */
	// 未テスト
	private Node splay(long key) {
		if (root == null) return null;
		dummy.left = null;
		dummy.right = null;
		Node l = dummy, r = dummy;
		Node t = root;
		while (true) {
			if (key < t.key) {
				if (t.left == null) break;
				if (key < t.left.key) {
					Node y = t.left;
					t.left = y.right;
					y.right = t;
					t = y;
					if (t.left == null) break;
				}
				r.left = t;
				r = t;
				t = t.left;
			} else if (key > t.key) {
				if (t.right == null) break;
				if (key > t.right.key) {
					Node y = t.right;
					t.right = y.left;
					y.left = t;
					t = y;
					if (t.right == null) break;
				}
				l.right = t;
				l = t;
				t = t.right;
			} else {
				break;
			}
		}
		l.right = t.left;
		r.left = t.right;
		t.left = dummy.right;
		t.right = dummy.left;
		root = t;
		return root;
	}

	/**
	 * key 以下の最大ノードと key より大きい最小ノードを同時に検索する。
	 * @param key 基準キー
	 * @param result 探索結果の格納先
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public void floorAndHigherNode(long key, Neighbors result) {
		if (root == null) {
			result.floor = null;
			result.higher = null;
			return;
		}
		splay(key);
		if (root.key <= key) {
			result.floor = root;
			result.higher = root.next;
		} else {
			result.floor = root.prev;
			result.higher = root;
		}
	}

	/**
	 * {@code key} 以下の最大キーを持つノードを返す。
	 * @param key 上限
	 * @return 該当ノード。存在しない場合は {@code null}
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public Node floorNode(long key) {
		if (root == null) return null;
		splay(key);
		if (root.key <= key) return root;
		return root.prev;
	}

	/**
	 * {@code key} 未満の最大キーを持つノードを返す。
	 * @param key 上限
	 * @return 該当ノード。存在しない場合は {@code null}
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public Node lowerNode(long key) {
		if (root == null) return null;
		splay(key);
		if (root.key < key) return root;
		return root.prev;
	}

	/**
	 * {@code key} より大きい最小キーを持つノードを返す。
	 * @param key 下限
	 * @return 該当ノード。存在しない場合は {@code null}
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public Node higherNode(long key) {
		if (root == null) return null;
		splay(key);
		if (root.key > key) return root;
		return root.next;
	}

	/**
	 * 最小キーを持つノードを返す。
	 * @return 最小キーのノード。空の場合は {@code null}
	 * @complexity O(1)
	 */
	// 未テスト
	public Node firstNode() {
		return first;
	}

	/** 空のマップを構築する。 */
	public LongLongSplayMap() {}

	/**
	 * {@code key} に {@code value} を設定する。
	 * @param key キー
	 * @param value 値
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public void put(long key, long value) {
		if (root == null) {
			root = allocateNode(key, value, null, null);
			size = 1;
			return;
		}
		splay(key);
		if (root.key == key) {
			root.value = value;
			return;
		}
		size++;
		if (key < root.key) {
			Node n = allocateNode(key, value, root.prev, root);
			n.left = root.left;
			n.right = root;
			root.left = null;
			root = n;
		} else {
			Node n = allocateNode(key, value, root, root.next);
			n.right = root.right;
			n.left = root;
			root.right = null;
			root = n;
		}
	}

	/**
	 * {@code key} を削除する。
	 * @param key 削除するキー
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public void remove(long key) {
		if (root == null) return;
		splay(key);
		if (root.key != key) return;
		size--;
		Node target = root;
		if (root.left == null) {
			root = root.right;
		} else {
			Node rightSubtree = root.right;
			root = root.left;
			splay(key);
			root.right = rightSubtree;
		}
		recycleNode(target);
	}

	/**
	 * {@code key} 以下の最大キーを返す。該当キーがない場合は {@link Long#MIN_VALUE}。
	 * @param key 上限
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public long floorKeyOrNone(long key) {
		Node node = floorNode(key);
		return node == null ? NO_KEY : node.key;
	}

	/**
	 * {@code key} より大きい最小キーを返す。該当キーがない場合は {@link Long#MIN_VALUE}。
	 * @param key 下限
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public long higherKeyOrNone(long key) {
		Node node = higherNode(key);
		return node == null ? NO_KEY : node.key;
	}

	/**
	 * {@code key} に対応する値を返す。キーが存在しない場合の値は未定義。
	 * @param key キー
	 * @return 対応する値
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public long get(long key) {
		if (root == null) throw new AssertionError("missing key: " + key);
		splay(key);
		if (root.key == key) return root.value;
		throw new AssertionError("missing key: " + key);
	}

	/**
	 * {@code key} の有無を返す。
	 * @param key 検索キー
	 * @return キーが存在する場合は {@code true}
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public boolean containsKey(long key) {
		if (root == null) return false;
		splay(key);
		return root.key == key;
	}

	/**
	 * キーと値の組数を返す。
	 * @return 組数
	 * @complexity O(1)
	 */
	// 未テスト
	public int size() {
		return size;
	}

	/**
	 * 未使用ノードを再利用するか、新しいノードを割り当てる。
	 * @param key ノードのキー
	 * @param value ノードの値
	 * @param pred 昇順で直前のノード
	 * @param succ 昇順で直後のノード
	 * @return 初期化済みノード
	 * @complexity O(1)
	 */
	private Node allocateNode(long key, long value, Node pred, Node succ) {
		Node node = freeHead;
		if (node == null) node = new Node();
		else freeHead = node.right;
		node.reset(key, value);
		node.prev = pred;
		node.next = succ;
		if (pred != null) pred.next = node;
		else first = node;
		if (succ != null) succ.prev = node;
		return node;
	}

	/**
	 * ノードを treap から切り離し、再利用リストへ移す。
	 * @param node 削除済みノード
	 * @complexity O(1)
	 */
	private void recycleNode(Node node) {
		if (node.prev != null) node.prev.next = node.next;
		else first = node.next;
		if (node.next != null) node.next.prev = node.prev;
		node.prev = null;
		node.next = null;
		node.left = null;
		node.right = freeHead;
		freeHead = node;
	}

	/**
	 * 全ての区間を昇順に result に追加する。
	 * @param result 格納先
	 * @complexity O(N)
	 */
	// 未テスト
	public void collectIntervals(java.util.List<long[]> result) {
		Node cur = first;
		while (cur != null) {
			result.add(new long[] {cur.key, cur.value});
			cur = cur.next;
		}
	}
}
