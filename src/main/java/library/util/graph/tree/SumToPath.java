package library.util.graph.tree;

import library.util.algebra.strategy.longs.LongRingStrategy;
import library.util.graph.tree.Tree.RerootResult;

/**
 * 木の頂点重みが固定されたとき、クエリパス P = path(a, b) に対して
 *
 *   sumToPath(a, b) = sum_{x in V} weight(path(proj(x), x))
 *
 * を O(1)（LCA を除く）で返すデータ構造。
 *
 * proj(x) = P 上の頂点のうち x に最も近いもの（x の P への射影）。
 * weight(path(u, ..., v)) = w[u] * ... * w[v]（u 側が左、ring の乗法）。
 * x が P 上にある場合、weight(path(x, x)) = w[x]。
 *
 * ### 前処理
 *
 * 辺 xy を切ったとき y 側の全頂点から y までのパス積の和を B_{y|x} とする。
 * これは sumPathWeights の RerootResult の branch[y]（y 側）・upper[y]（x=parent[y] 側）に対応する。
 *
 * 単頂点パス {y} のときの答え:
 *   F[y] = reroot[y]
 *
 * パスを端点 p から子 c へ延ばしたときの差分:
 *   Delta(p -> c) = B_{c|p} - B_{c|p} * w[p]
 *                = ring.sub(branch[c], ring.mul(branch[c], w[p]))
 *
 * 根 r からの累積:
 *   D[r] = 0
 *   D[c] = D[p] + Delta(p -> c)
 *
 * ### クエリ
 *
 *   sumToPath(a, b, l) = F[l] + (D[a] - D[l]) + (D[b] - D[l])
 *
 * ここで l = LCA(a, b)。
 *
 * 加法の引き算は使うが、乗法の可換性・乗法逆元は不要。
 *
 * 前処理: O(N)（LCA の前処理を除く）
 * クエリ: O(1)（LCA を除く）
 */
public class SumToPath {

    /** D[v] = 根から v へ下向きに差分を累積した値 */
    private final long[] D;

    /** F[v] = reroot[v]。単頂点パス {v} のときの答え */
    private final long[] F;

    /** branch[v] = B_{v|parent[v]}。辺 {parent[v],v} を切った v 側の積の和 */
    private final long[] branch;

    /** upper[v] = B_{parent[v]|v}。辺 {parent[v],v} を切った parent[v] 側の積の和 */
    private final long[] upper;

    /** クエリで使う環 */
    private final LongRingStrategy ring;

    /**
     * 頂点重み w[v] と環 ring が与えられたとき、前処理を行う。
     *
     * T(N) = O(N)（sumPathWeights の O(N) を含む。LCA の前処理を除く）
     *
     * @param tree  根付き木（rooted 済み）
     * @param w     頂点重み配列。w[v] は ring 上の元
     * @param ring  (long, +, -, *) の環。乗法の可換性・逆元は不要
     * @throws AssertionError tree が根付きでない場合
     */
    // 未テスト
    public SumToPath(Tree tree, long[] w, LongRingStrategy ring) {
        if (!tree.isRooted()) throw new AssertionError("tree must be rooted");
        this.ring = ring;

        RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(tree, w, ring);

        int N = tree.N;
        int root = tree.root();
        int[] bfs = tree.bfsOrder();

        F      = new long[N];
        branch = new long[N];
        upper  = new long[N];
        D      = new long[N];

        for (int v = 0; v < N; v++) {
            F[v]      = res.reroot[v];
            branch[v] = res.branch[v];
        }
        for (int i = 1; i < N; i++) {
            int v = bfs[i];
            upper[v] = res.upper[v];
        }

        D[root] = ring.zero();
        for (int i = 1; i < N; i++) {
            int c = bfs[i];
            int p = tree.parent(c);
            // Delta(p -> c) = branch[c] - branch[c] * w[p]
            long delta = ring.sub(branch[c], ring.mul(branch[c], w[p]));
            D[c] = ring.add(D[p], delta);
        }
    }

    /**
     * sum_{x in V} weight(path(proj(x), x)) を返す。
     *
     * l = LCA(a, b) として、
     *   sumToPath(a, b) = F[l] + (D[a] - D[l]) + (D[b] - D[l])
     *
     * T(1) = O(1)（LCA を除く）
     *
     * @param a パスの一端
     * @param b パスの他端
     * @param l LCA(a, b)
     * @return sumToPath(a, b)
     */
    // 未テスト
    public long sumToPath(int a, int b, int l) {
        // F[l] + (D[a] - D[l]) + (D[b] - D[l])
        return ring.add(ring.add(F[l], ring.sub(D[a], D[l])), ring.sub(D[b], D[l]));
    }

    /**
     * 辺 {parent[v], v} を切ったときの v 側の積の和（B_{v|parent[v]}）を返す。
     * reroot の branch[v] に相当する。
     *
     * T(1) = O(1)
     *
     * @param v 頂点（根以外）
     * @return branch[v]
     */
    // 未テスト
    public long branch(int v) {
        return branch[v];
    }

    /**
     * 辺 {parent[v], v} を切ったときの parent[v] 側の積の和（B_{parent[v]|v}）を返す。
     * reroot の upper[v] に相当する。
     *
     * T(1) = O(1)
     *
     * @param v 頂点（根以外）
     * @return upper[v]
     */
    // 未テスト
    public long upper(int v) {
        return upper[v];
    }

    /**
     * 単頂点パス {v} のときの答え（= reroot[v]）を返す。
     *
     * T(1) = O(1)
     *
     * @param v 頂点
     * @return F[v]
     */
    // 未テスト
    public long singlePath(int v) {
        return F[v];
    }
}
