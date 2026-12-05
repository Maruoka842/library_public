package library.util;

import java.util.ArrayList;
import java.util.List;

import library.util.collections.LongLongSplayMap;

/** 整数定義域 [L, R) 上の互いに素な半開区間集合。 */
public class LongIntervalSetWithAdjacentMerging {
	private final long left;
	private final long right;
	private final LongLongSplayMap intervals = new LongLongSplayMap();
	private final LongLongSplayMap.Neighbors neighbors = new LongLongSplayMap.Neighbors();

	// 直前に探索した未被覆区間の有効フラグ
	private boolean lastGapValid;
	// 直前に探索した未被覆区間の左側に隣接するノード
	private LongLongSplayMap.Node lastFloor;
	// 直前に探索した未被覆区間の右側に隣接するノード
	private LongLongSplayMap.Node lastHigher;
	// 直前に探索した未被覆区間の左端
	private long lastGapStart;
	// 直前に探索した未被覆区間の右端
	private long lastGapEnd;

	// 直前に探索した被覆区間の有効フラグ
	private boolean lastCoveredValid;
	// 直前に探索した被覆区間のノード
	private LongLongSplayMap.Node lastCoveredFloor;
	// 直前に探索した被覆区間の右側に隣接するノード
	private LongLongSplayMap.Node lastCoveredHigher;
	// 直前に探索した被覆区間の右端
	private long lastCoveredR;

	// Interval インスタンスの再利用バッファ
	private final Interval[] intervalCache = new Interval[] {
		new Interval(0, 0, false), new Interval(0, 0, false),
		new Interval(0, 0, false), new Interval(0, 0, false),
		new Interval(0, 0, false), new Interval(0, 0, false),
		new Interval(0, 0, false), new Interval(0, 0, false)
	};
	// 再利用バッファの循環インデックス
	private int cacheIdx;

	/**
	 * 区間 [l, r) と被覆状態 x を持つオブジェクトを返す。
	 * @param l 左端
	 * @param r 右端
	 * @param x 被覆状態
	 * @return 区間オブジェクト
	 * @complexity O(1)
	 */
	// 未テスト
	private Interval makeInterval(long l, long r, boolean x) {
		Interval it = intervalCache[cacheIdx = (cacheIdx + 1) & 7];
		it.l = l;
		it.r = r;
		it.x = x;
		return it;
	}

	/**
	 * 定義域 [l, r) 上の空集合を構築する。
	 * @param l 定義域の左端
	 * @param r 定義域の右端
	 * @complexity O(1)
	 */
	// 未テスト
	public LongIntervalSetWithAdjacentMerging(long l, long r) {
		if (l > r) throw new IllegalArgumentException("l must be <= r");
		left = l;
		right = r;
	}

	/**
	 * [l, r) を集合に追加し、重なる区間および隣接区間を併合する。
	 * @param l 左端
	 * @param r 右端
	 * @complexity O((k + 1) log N) expected, k は併合される区間数
	 */
	// 未テスト
	public void add(long l, long r) {
	    long a = Math.max(l, left), b = Math.min(r, right);
	    if (a >= b) return;

	    if (lastGapValid && a >= lastGapStart && b <= lastGapEnd) {
	        LongLongSplayMap.Node floor = lastFloor;
	        LongLongSplayMap.Node higher = lastHigher;
	        lastGapValid = false;
	        lastCoveredValid = false;
	        boolean touchFloor = (floor != null && a == floor.value);
	        boolean touchHigher = (higher != null && b == higher.key);

	        if (touchFloor && touchHigher) {
	            floor.value = higher.value;
	            intervals.remove(higher.key);
	            return;
	        }
	        if (touchFloor) {
	            floor.value = b;
	            if (b < lastGapEnd) {
	                lastGapStart = b;
	                lastFloor = floor;
	                lastHigher = higher;
	                lastGapValid = true;
	            }
	            return;
	        }
	        if (touchHigher) {
	            higher.key = a;
	            if (a > lastGapStart) {
	                lastGapEnd = a;
	                lastFloor = floor;
	                lastHigher = higher;
	                lastGapValid = true;
	            }
	            return;
	        }
	        intervals.put(a, b);
	        return;
	    }
	    lastGapValid = false;
	    lastCoveredValid = false;

	    LongLongSplayMap.Node p = intervals.floorNode(a);
	    if (p != null && p.value >= a) {
	        // 前と重なる/隣接 → ノードはそのまま、右端だけ伸ばす
	        if (p.value >= b) return;
	        p.value = b;
	        LongLongSplayMap.Node nx = p.next;
	        while (nx != null && nx.key <= p.value) {
	            if (nx.value > p.value) p.value = nx.value;
	            LongLongSplayMap.Node toRemove = nx;
	            nx = nx.next;
	            intervals.remove(toRemove.key);
	        }
	    } else {
	        // 新規区間: 先に後続を吸収してから put を1回だけ
	        long end = b;
	        LongLongSplayMap.Node nx = p == null ? intervals.firstNode() : p.next;
	        while (nx != null && nx.key <= end) {
	            if (nx.value > end) end = nx.value;
	            LongLongSplayMap.Node toRemove = nx;
	            nx = nx.next;
	            intervals.remove(toRemove.key);
	        }
	        intervals.put(a, end);
	    }
	}
	
	/**
	 * [l, r) の被覆状態を設定する。
	 * @param l 左端
	 * @param r 右端
	 * @param value true の場合は被覆、false の場合は未被覆
	 * @complexity O((k + 1) log N) expected, k は併合または分割される区間数
	 */
	// 未テスト
	public void put(long l, long r, boolean value) {
		if (!value) remove(l, r);
		else add(l, r);
	}

	/**
	 * [l, r) を集合から削除する。
	 * @param l 左端
	 * @param r 右端
	 * @complexity O((k + 1) log N) expected, k は交差する区間数
	 */
	// 未テスト
	public void remove(long l, long r) {
		lastGapValid = false;
		lastCoveredValid = false;
		long a = Math.max(l, left);
		long b = Math.min(r, right);
		if (a >= b) return;
		long key = intervals.floorKeyOrNone(a);
		if (key != Long.MIN_VALUE && intervals.get(key) > a) {
			long end = intervals.get(key);
			intervals.remove(key);
			if (key < a) intervals.put(key, a);
			if (end > b) {
				intervals.put(b, end);
				return;
			}
		}
		long next = intervals.higherKeyOrNone(a - 1);
		while (next != Long.MIN_VALUE && next < b) {
			long end = intervals.get(next);
			intervals.remove(next);
			if (end > b) {
				intervals.put(b, end);
				break;
			}
			next = intervals.higherKeyOrNone(a);
		}
	}

	/**
	 * pos が集合に含まれるか判定する。
	 * @param pos 判定する整数
	 * @return pos が集合に含まれる場合は {@code true}
	 * @complexity O(log N) expected
	 */
	// 未テスト
	public boolean contains(long pos) {
		if (pos < left || pos >= right) return false;
		long key = intervals.floorKeyOrNone(pos);
		return key != Long.MIN_VALUE && pos < intervals.get(key);
	}

	/**
	 * pos を含む、同じ被覆状態が続く最大の半開区間を返す。
	 * <p>
	 * 直前の get や add の結果をキャッシュしているため、直前に返した区間の近くや
	 * 直後の位置への問い合わせは、木を探索せずに O(1) で答える。
	 * <p>
	 * <b>戻り値の有効期間:</b> 返される {@link Interval} は 8 個のオブジェクトを循環して
	 * 再利用しているため、同じ集合に対して get を 8 回呼ぶと、最初に返したオブジェクトは
	 * 上書きされる。また、add や remove を呼んだあとの内容も保証されない。
	 * 結果を後で使う場合は、l, r, x をローカル変数にコピーすること。
	 * 戻り値をリストや配列に保持してはならない。
	 *
	 * @param pos
	 * 		定義域内の位置
	 * @return pos を含む区間 [l, r) と、その区間が集合に含まれるか（再利用バッファ内のオブジェクト）
	 * @throws AssertionError
	 * 		pos が [left, right) の外にある場合
	 * @complexity 直前の結果の近くなら O(1)、それ以外は O(log N) amortized
	 */
	// 未テスト
	public Interval getTransient(long pos) {
		if (pos < left || pos >= right) throw new AssertionError();
		if (lastCoveredValid && pos == lastCoveredR) {
			LongLongSplayMap.Node floor = lastCoveredFloor;
			LongLongSplayMap.Node higher = lastCoveredHigher;
			long end = higher == null ? right : higher.key;
			long gapStart = pos;
			lastGapValid = true;
			lastCoveredValid = false;
			lastFloor = floor;
			lastHigher = higher;
			lastGapStart = gapStart;
			lastGapEnd = end;
			return makeInterval(gapStart, end, false);
		}
		if (lastGapValid && pos >= lastGapStart && pos < lastGapEnd) {
			return makeInterval(lastGapStart, lastGapEnd, false);
		}
		intervals.floorAndHigherNode(pos, neighbors);
		LongLongSplayMap.Node floor = neighbors.floor;
		if (floor != null && pos < floor.value) {
			lastGapValid = false;
			lastCoveredValid = true;
			lastCoveredFloor = floor;
			lastCoveredHigher = neighbors.higher;
			lastCoveredR = floor.value;
			return makeInterval(floor.key, floor.value, true);
		}
		LongLongSplayMap.Node higher = neighbors.higher;
		long end = higher == null ? right : higher.key;
		long gapStart = floor == null ? left : floor.value;
		lastGapValid = true;
		lastCoveredValid = false;
		lastFloor = floor;
		lastHigher = higher;
		lastGapStart = gapStart;
		lastGapEnd = end;
		return makeInterval(gapStart, end, false);
	}

	/** 区間 [l, r) とその被覆状態。 */
	public static final class Interval {
		/** 左端（含む） */
		public long l;
		/** 右端（含まない） */
		public long r;
		/** 区間が集合に含まれる場合は true */
		public boolean x;

		private Interval(long l, long r, boolean x) {
			this.l = l;
			this.r = r;
			this.x = x;
		}
	}

	/**
	 * 集合内の最大連結区間数を返す。
	 * @return 区間数
	 * @complexity O(1)
	 */
	// 未テスト
	public int intervalCount() {
		return intervals.size();
	}

	/**
	 * 含有区間を昇順に返す。各要素は [l, r) を表す。
	 * @return 含有区間の一覧
	 * @complexity O(N)
	 */
	// 未テスト
	public List<long[]> intervals() {
		ArrayList<long[]> result = new ArrayList<>(intervals.size());
		intervals.collectIntervals(result);
		return result;
	}
}
