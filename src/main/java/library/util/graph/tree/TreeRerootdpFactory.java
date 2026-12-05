package library.util.graph.tree;

import library.util.algebra.strategy.longs.LongSemiRingStrategy;
import library.util.graph.tree.Tree.RerootResult;
import library.util.graph.tree.Tree.RerootStrategy;

public class TreeRerootdpFactory {

    /**
     * 各頂点 r に対して f(r) = sum_{v=0}^{N-1} weight(path(r, v)) を返す。
     *
     * path(r, v) の頂点列を r = u_1, u_2, ..., u_k = v としたとき、
     * weight(path(r, v)) = w[u_1] * w[u_2] * ... * w[u_k] （ring の乗法）。
     *
     * DP 状態 s[v]: 頂点 v を部分木の根としたとき、
     * s[v] = sum_{u in subtree(v)} weight(path(v, u))
     *
     * 遷移（c は v の子）:
     *   leaf(v)     = w[v]
     *   merge(a, b) = ring.add(a, b)
     *   up(s, v)    = w[v] * (1 + s) = ring.mul(w[v], ring.add(ring.one(), s))
     *
     * up の正当性:
     *   v から部分木内の各頂点 u へのパスは v が先頭なので weight(path(v,u)) = w[v] * weight(path(c,u))。
     *   v 自身へのパスの重みは w[v] = w[v] * 1。
     *   よって s[v] = w[v] * (1 + s[c1] + s[c2] + ...) = w[v] * (1 + merge(s[c1], s[c2], ...))。
     *
     * ring.mul は左乗算のみ使用するため、ring の乗法は非可換でよい。
     *
     * 計算量: O(N)
     *
     * @param tree  根付き木（rooted 済み）
     * @param w     頂点重み配列。w[v] は ring 上の元
     * @param ring  (long, +, *) の半環。+ は可換モノイド
     * @return RerootResult<Long>。
     *         ret.reroot[r] = f(r)。
     *         辺 {u, v}（u = parent[v]）で木をカットしたとき、
     *         ret.branch[v] = Tv を v 根としたときの s[v]、
     *         ret.upper[v]  = Tu を u 根としたときの s[u]。
     * @throws AssertionError tree が根付きでない場合
     */
    // 未テスト
    public static RerootResult<Long> sumPathWeights(Tree tree, long[] w, LongSemiRingStrategy ring) {
        return tree.rerootDP(new RerootStrategy<Long>() {
            @Override
            public Long merge(Long a, Long b) {
                return ring.add(a, b);
            }

            @Override
            public Long up(Long s, int v) {
                // path(v, u) = w[v] * path(c, u)、v 自身は w[v] * 1
                return ring.mul(w[v], ring.add(ring.one(), s));
            }

            @Override
            public Long leaf(int v) {
                return w[v];
            }
        });
    }
}
