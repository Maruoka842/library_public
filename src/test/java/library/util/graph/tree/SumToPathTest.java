package library.util.graph.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;

import library.util.algebra.strategy.longs.LongRingStrategy;

public class SumToPathTest {

    private static final LongRingStrategy LONG_RING = new LongRingStrategy() {
        @Override public long zero() { return 0; }
        @Override public long one()  { return 1; }
        @Override public long add(long a, long b) { return a + b; }
        @Override public long mul(long a, long b) { return a * b; }
        @Override public long neg(long a) { return -a; }
        @Override public boolean equals(long a, long b) { return a == b; }
    };

    /**
     * ブルートフォース:
     * 各頂点 x について proj(x) を BFS で求め、
     * weight(path(proj(x), x)) の和を返す。
     * path(proj(x),x) = proj(x) 側が先頭の積。
     */
    private long bruteForce(int n, int[][] graph, long[] w, int a, int b) {
        // BFS で a から全頂点への親を求め、path(a,b) の頂点集合を作る
        int[] parentFromA = new int[n];
        Arrays.fill(parentFromA, -1);
        parentFromA[a] = a;
        int[] bfsArr = new int[n];
        int head = 0, tail = 0;
        bfsArr[tail++] = a;
        while (head < tail) {
            int v = bfsArr[head++];
            for (int u : graph[v]) {
                if (parentFromA[u] != -1) continue;
                parentFromA[u] = v;
                bfsArr[tail++] = u;
            }
        }
        boolean[] onPath = new boolean[n];
        {
            int v = b;
            while (v != a) { onPath[v] = true; v = parentFromA[v]; }
            onPath[a] = true;
        }

        // 各頂点 x について proj(x) を BFS で求め、積を計算する
        long ans = 0;
        int[] par  = new int[n];
        int[] bfsQ = new int[n + 1]; // path 上の頂点もキューに入る可能性があるため +1 は不要だが念のため
        for (int x = 0; x < n; x++) {
            if (onPath[x]) {
                ans += w[x];
                continue;
            }
            // x から BFS して onPath に最初に触れた頂点が proj(x)
            Arrays.fill(par, -1);
            par[x] = -2; // 訪問済みマーク（par[x] は辿らないので番兵）
            int h = 0, t = 0;
            bfsQ[t++] = x;
            int proj = -1;
            outer:
            while (h < t) {
                int v = bfsQ[h++];
                for (int u : graph[v]) {
                    if (par[u] != -1) continue;
                    par[u] = v;
                    if (onPath[u]) { proj = u; break outer; }
                    bfsQ[t++] = u;
                }
            }
            // x から proj を辿り pathArr に x 側先頭で格納し、末尾から積を取る
            // par[proj] を起点に x まで辿る（par[x] は -2 なので使わない）
            int pathLen = 0;
            int[] pathArr = new int[n];
            int cur = proj;
            pathArr[pathLen++] = proj;
            while (cur != x) { cur = par[cur]; pathArr[pathLen++] = cur; }
            // pathArr は proj 側先頭、x 側末尾なので先頭から積を取る
            long prod = 1;
            for (int i = 0; i < pathLen; i++) prod *= w[pathArr[i]];
            ans += prod;
        }
        return ans;
    }

    private int[][] buildGraph(int n, List<int[]> edges) {
        int[] deg = new int[n];
        for (int[] e : edges) { deg[e[0]]++; deg[e[1]]++; }
        int[][] g = new int[n][];
        for (int i = 0; i < n; i++) g[i] = new int[deg[i]];
        int[] idx = new int[n];
        for (int[] e : edges) {
            g[e[0]][idx[e[0]]++] = e[1];
            g[e[1]][idx[e[1]]++] = e[0];
        }
        return g;
    }

    @Test
    public void testSingleVertex() {
        Tree t = new Tree(1);
        t.rooted(0);
        long[] w = { 7 };
        SumToPath stp = new SumToPath(t, w, LONG_RING);
        // path(0,0): proj(0)=0, weight = w[0] = 7
        assertEquals(7L, stp.sumToPath(0, 0, 0));
    }

    @Test
    public void testEdge() {
        // 0 -- 1, w={2,3}
        Tree t = new Tree(2);
        t.addEdge(0, 1);
        t.rooted(0);
        long[] w = { 2, 3 };
        SumToPath stp = new SumToPath(t, w, LONG_RING);
        int[][] g = buildGraph(2, List.of(new int[]{0, 1}));

        // path(0,1): 両頂点がパス上。weight(0,0)=2, weight(1,1)=3. sum=5
        assertEquals(bruteForce(2, g, w, 0, 1), stp.sumToPath(0, 1, t.lca(0, 1)));
        // path(0,0): proj(0)=0, proj(1)=0. weight(0,0)=2, weight(0,1)=2*3=6. sum=8
        assertEquals(bruteForce(2, g, w, 0, 0), stp.sumToPath(0, 0, t.lca(0, 0)));
        // path(1,1): proj(0)=1, proj(1)=1. weight(1,0)=3*2=6, weight(1,1)=3. sum=9
        assertEquals(bruteForce(2, g, w, 1, 1), stp.sumToPath(1, 1, t.lca(1, 1)));
    }

    @Test
    public void testExampleFromSpec() {
        // 重み 2,3,5 の一本道 0-1-2。パス {1}: 答え=2*3+3+5*3=24。パス {1,2}: 答え=14
        Tree t = new Tree(3);
        t.addEdge(0, 1);
        t.addEdge(1, 2);
        t.rooted(0);
        long[] w = { 2, 3, 5 };
        SumToPath stp = new SumToPath(t, w, LONG_RING);
        int[][] g = buildGraph(3, List.of(new int[]{0,1}, new int[]{1,2}));

        // path {1} = sumToPath(1,1,1)
        assertEquals(24L, stp.sumToPath(1, 1, 1));
        assertEquals(bruteForce(3, g, w, 1, 1), stp.sumToPath(1, 1, 1));
        // path {1,2} = sumToPath(1,2,1)
        assertEquals(14L, stp.sumToPath(1, 2, 1));
        assertEquals(bruteForce(3, g, w, 1, 2), stp.sumToPath(1, 2, 1));
    }

    @Test
    public void testRandomAgainstBruteForce() {
        Random rnd = new Random(42);
        for (int n = 1; n <= 10; n++) {
            for (int tc = 0; tc < 100; tc++) {
                Tree t = new Tree(n);
                List<int[]> edges = new ArrayList<>();
                for (int v = 1; v < n; v++) {
                    int p = rnd.nextInt(v);
                    t.addEdge(p, v);
                    edges.add(new int[]{ p, v });
                }
                t.rooted(0);
                long[] w = new long[n];
                for (int i = 0; i < n; i++) w[i] = rnd.nextInt(5) + 1;

                SumToPath stp = new SumToPath(t, w, LONG_RING);
                int[][] g = buildGraph(n, edges);

                for (int a = 0; a < n; a++) {
                    for (int b = 0; b < n; b++) {
                        int l = t.lca(a, b);
                        assertEquals(bruteForce(n, g, w, a, b), stp.sumToPath(a, b, l),
                            "n=" + n + " tc=" + tc + " a=" + a + " b=" + b
                            + " w=" + Arrays.toString(w));
                    }
                }
            }
        }
    }
}
