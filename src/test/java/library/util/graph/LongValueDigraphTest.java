package library.util.graph;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

public class LongValueDigraphTest {
    /** 固定サイズの距離・親・到達不能な負閉路を検証する。計算量 O(1)。未テスト。 */
    @Test
    public void acceptsRedundantNegativeEdges() {
        LongValueDigraph g = new LongValueDigraph(5);
        g.addEdge(2, 0, 5);
        g.addEdge(2, 1, 2);
        g.addEdge(0, 1, -3);
        g.addEdge(3, 4, -2);
        g.addEdge(4, 3, 1);
        var result = g.tryDijkstraIgnoringNegativeEdges(2).orElseThrow();
        assertArrayEquals(new long[] {5, 2, 0, Long.MAX_VALUE, Long.MAX_VALUE}, result.dist());
        assertArrayEquals(new int[] {2, 2, -1, -1, -1}, result.parent());
        g.addEdge(0, 1, -2);
        assertTrue(g.tryDijkstraIgnoringNegativeEdges(2).isPresent());
    }

    /** 固定サイズの距離短縮・到達可能性変化・負閉路を検証する。計算量 O(1)。未テスト。 */
    @Test
    public void rejectsImprovingNegativeEdges() {
        LongValueDigraph g = new LongValueDigraph(3);
        g.addEdge(0, 1, 5);
        g.addEdge(0, 2, 3);
        g.addEdge(1, 2, -3);
        assertTrue(g.tryDijkstraIgnoringNegativeEdges(0).isEmpty());
        LongValueDigraph newlyReachable = new LongValueDigraph(2);
        newlyReachable.addEdge(0, 1, -1);
        assertTrue(newlyReachable.tryDijkstraIgnoringNegativeEdges(0).isEmpty());
        LongValueDigraph cycle = new LongValueDigraph(2);
        cycle.addEdge(0, 1, 1);
        cycle.addEdge(1, 0, -2);
        assertTrue(cycle.tryDijkstraIgnoringNegativeEdges(0).isEmpty());
        cycle.addEdge(0, 0, -1);
        assertTrue(cycle.tryDijkstraIgnoringNegativeEdges(0).isEmpty());
    }

    /** 固定サイズの非負辺・零閉路・多重辺を検証する。計算量 O(1)。未テスト。 */
    @Test
    public void matchesDijkstraWithoutNegativeEdges() {
        LongValueDigraph g = new LongValueDigraph(4);
        g.addEdge(0, 1, 8);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 6);
        g.addEdge(1, 2, 0);
        g.addEdge(2, 1, 0);
        var result = g.tryDijkstraIgnoringNegativeEdges(0).orElseThrow();
        assertArrayEquals(g.dijkstra(0).dist(), result.dist());
        assertArrayEquals(new int[] {-1, 0, 1, -1}, result.parent());
    }

    /** 固定サイズの long 境界で加算の安全性を検証する。計算量 O(1)。未テスト。 */
    @Test
    public void handlesLongBoundaries() {
        LongValueDigraph g = new LongValueDigraph(3);
        g.addEdge(0, 1, Long.MAX_VALUE - 1);
        g.addEdge(0, 2, 1);
        g.addEdge(1, 2, Long.MAX_VALUE);
        g.addEdge(1, 2, -(Long.MAX_VALUE - 2));
        assertArrayEquals(new long[] {0, Long.MAX_VALUE - 1, 1},
                g.tryDijkstraIgnoringNegativeEdges(0).orElseThrow().dist());
        g.addEdge(1, 2, Long.MIN_VALUE);
        assertTrue(g.tryDijkstraIgnoringNegativeEdges(0).isEmpty());
    }

    /**
     * 固定サイズの小規模な有向グラフにおける Dial 法の距離および最短路木（親）の正当性を検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialSmallGraph() {
        LongValueDigraph g = new LongValueDigraph(5);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 0);
        g.addEdge(3, 4, 3);
        // 頂点 4 へのパス: 0 -> 1 -> 3 -> 4 (コスト 2 + 0 + 3 = 5)
        // 頂点 2 へのパス: 0 -> 1 -> 2 (コスト 2 + 1 = 3)
        var resAuto = g.dial(0);
        var resExplicit = g.dial(0, 5);
        long[] expectedDist = {0, 2, 3, 2, 5};
        assertArrayEquals(expectedDist, resAuto.dist());
        assertArrayEquals(expectedDist, resExplicit.dist());
        assertArrayEquals(new int[] {-1, 0, 1, 1, 3}, resAuto.parent());
        assertArrayEquals(new int[] {-1, 0, 1, 1, 3}, resExplicit.parent());
    }

    /**
     * ランダムな有向グラフに対し、Dial 法と Dijkstra 法の結果の一致を検証する。
     * 計算量: 時間 O(T · (N + M · log N))、追加空間 O(N + M + W)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialMatchesDijkstraRandom() {
        Random rnd = new Random(42);
        int trials = 50;
        for (int t = 0; t < trials; t++) {
            int N = rnd.nextInt(40) + 1;
            int M = rnd.nextInt(100);
            LongValueDigraph g = new LongValueDigraph(N);
            int maxW = rnd.nextInt(15);
            for (int i = 0; i < M; i++) {
                int u = rnd.nextInt(N);
                int v = rnd.nextInt(N);
                long w = rnd.nextInt(maxW + 1);
                g.addEdge(u, v, w);
            }
            int src = rnd.nextInt(N);
            var dijkstraRes = g.dijkstra(src);
            var dialRes = g.dial(src);
            var dialExplicitRes = g.dial(src, maxW);
            assertArrayEquals(dijkstraRes.dist(), dialRes.dist());
            assertArrayEquals(dijkstraRes.dist(), dialExplicitRes.dist());

            for (int v = 0; v < N; v++) {
                if (dialRes.dist()[v] != Long.MAX_VALUE && v != src) {
                    int p = dialRes.parent()[v];
                    assertTrue(p >= 0 && p < N);
                    boolean foundValidEdge = false;
                    for (var e : g.adj[p]) {
                        if (e.dst == v && dialRes.dist()[p] + e.cost == dialRes.dist()[v]) {
                            foundValidEdge = true;
                            break;
                        }
                    }
                    assertTrue(foundValidEdge);
                }
            }
        }
    }

    /**
     * 負辺、不正な始点、不正な maxWeight、上限超過に対して期待通り例外が送出されることを検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialExceptions() {
        LongValueDigraph g = new LongValueDigraph(3);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, -1);
        assertThrows(AssertionError.class, () -> g.dial(0));
        assertThrows(AssertionError.class, () -> g.dial(0, 5));

        LongValueDigraph g2 = new LongValueDigraph(3);
        g2.addEdge(0, 1, 5);
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, 3));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(-1));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(3));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, -1));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, 10_000_001));
    }
}
