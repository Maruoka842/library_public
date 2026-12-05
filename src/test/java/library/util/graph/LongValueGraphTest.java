package library.util.graph;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;

import org.junit.jupiter.api.Test;

public class LongValueGraphTest {

    /**
     * 固定サイズの小規模な無向グラフにおける Dial 法の最短距離計算の正当性を検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialSmallGraph() {
        LongValueGraph g = new LongValueGraph(5);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 5);
        g.addEdge(1, 2, 1);
        g.addEdge(1, 3, 0);
        g.addEdge(3, 4, 3);
        long[] expectedDist = {0, 2, 3, 2, 5};
        long[] resAuto = g.dial(0);
        long[] resExplicit = g.dial(0, 5);
        assertArrayEquals(expectedDist, resAuto);
        assertArrayEquals(expectedDist, resExplicit);
    }

    /**
     * ランダムな無向グラフに対し、Dial 法と Dijkstra 法の結果の一致を検証する。
     * 計算量: 時間 O(T · (N + M · log N))、追加空間 O(N + M + W)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialMatchesDijkstraRandom() {
        Random rnd = new Random(12345);
        int trials = 50;
        for (int t = 0; t < trials; t++) {
            int N = rnd.nextInt(30) + 1;
            int M = rnd.nextInt(60);
            LongValueGraph g = new LongValueGraph(N);
            int maxW = rnd.nextInt(15);
            for (int i = 0; i < M; i++) {
                int u = rnd.nextInt(N);
                int v = rnd.nextInt(N);
                long w = rnd.nextInt(maxW + 1);
                g.addEdge(u, v, w);
            }
            int src = rnd.nextInt(N);
            long[] dijkstraDist = g.dijkstra(src);
            long[] dialDist = g.dial(src);
            long[] dialExplicitDist = g.dial(src, maxW);
            assertArrayEquals(dijkstraDist, dialDist);
            assertArrayEquals(dijkstraDist, dialExplicitDist);
        }
    }

    /**
     * 非連結グラフにおける到達不能頂点の距離が Long.MAX_VALUE になることを検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialDisconnected() {
        LongValueGraph g = new LongValueGraph(4);
        g.addEdge(0, 1, 3);
        g.addEdge(2, 3, 4);
        long[] dist = g.dial(0);
        long[] expected = {0, 3, Long.MAX_VALUE, Long.MAX_VALUE};
        assertArrayEquals(expected, dist);
    }

    /**
     * 全ての辺重みが 0 であるグラフにおける Dial 法の正当性を検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialZeroWeight() {
        LongValueGraph g = new LongValueGraph(3);
        g.addEdge(0, 1, 0);
        g.addEdge(1, 2, 0);
        long[] dist = g.dial(0);
        long[] expected = {0, 0, 0};
        assertArrayEquals(expected, dist);
    }

    /**
     * 負辺、不正な始点、不正な maxWeight、上限超過に対して期待通り例外が送出されることを検証する。
     * 計算量: 時間 O(1)、追加空間 O(1)。
     * 未テスト
     */
    // 未テスト
    @Test
    public void testDialExceptions() {
        LongValueGraph g = new LongValueGraph(3);
        g.addEdge(0, 1, 2);
        g.addEdge(1, 2, -1);
        assertThrows(AssertionError.class, () -> g.dial(0));
        assertThrows(AssertionError.class, () -> g.dial(0, 5));

        LongValueGraph g2 = new LongValueGraph(3);
        g2.addEdge(0, 1, 5);
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, 3));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(-1));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(3));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, -1));
        assertThrows(IllegalArgumentException.class, () -> g2.dial(0, 10_000_001));
    }
}
