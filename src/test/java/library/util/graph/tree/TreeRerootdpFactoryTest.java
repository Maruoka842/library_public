package library.util.graph.tree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;
import java.util.Random;

import org.junit.jupiter.api.Test;

import library.util.algebra.strategy.longs.LongSemiRingStrategy;
import library.util.graph.tree.Tree.RerootResult;

public class TreeRerootdpFactoryTest {

    /** 標準整数加法・乗法の半環 */
    private static final LongSemiRingStrategy LONG_RING = new LongSemiRingStrategy() {
        @Override public long zero() { return 0; }
        @Override public long one()  { return 1; }
        @Override public long add(long a, long b) { return a + b; }
        @Override public long mul(long a, long b) { return a * b; }
        @Override public boolean equals(long a, long b) { return a == b; }
    };

    /**
     * ブルートフォース: 根 r を BFS で固定し、
     * sum_{v} weight(path(r, v)) を計算する。
     */
    private long bruteForceF(int n, List<int[]> edges, long[] w, int root) {
        List<Integer>[] graph = new List[n];
        for (int i = 0; i < n; i++) graph[i] = new ArrayList<>();
        for (int[] e : edges) {
            graph[e[0]].add(e[1]);
            graph[e[1]].add(e[0]);
        }
        int[] parent = new int[n];
        Arrays.fill(parent, -1);
        Queue<Integer> queue = new ArrayDeque<>();
        parent[root] = root;
        queue.add(root);
        while (!queue.isEmpty()) {
            int v = queue.poll();
            for (int u : graph[v]) {
                if (parent[u] != -1) continue;
                parent[u] = v;
                queue.add(u);
            }
        }
        long sum = 0;
        for (int v = 0; v < n; v++) {
            List<Integer> path = new ArrayList<>();
            int u = v;
            while (true) {
                path.add(u);
                if (u == root) break;
                u = parent[u];
            }
            long prod = 1;
            for (int i = path.size() - 1; i >= 0; i--) {
                prod *= w[path.get(i)];
            }
            sum += prod;
        }
        return sum;
    }

    @Test
    public void testSingleVertex() {
        Tree t = new Tree(1);
        t.rooted(0);
        long[] w = { 5 };
        RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(t, w, LONG_RING);
        // root=0: path(0,0) = w[0] = 5
        assertEquals(5L, res.reroot[0]);
    }

    @Test
    public void testEdge() {
        // 0 -- 1
        Tree t = new Tree(2);
        t.addEdge(0, 1);
        t.rooted(0);
        long[] w = { 2, 3 };
        // root=0: path(0,0)=2, path(0,1)=6. sum=8
        // root=1: path(1,1)=3, path(1,0)=6. sum=9
        RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(t, w, LONG_RING);
        assertEquals(8L, res.reroot[0]);
        assertEquals(9L, res.reroot[1]);
        // 辺 {0,1} のカット: branch[1]=s[1 as root of T1]=3, upper[1]=s[0 as root of T0]=2
        assertEquals(3L, res.branch[1]);
        assertEquals(2L, res.upper[1]);
    }

    @Test
    public void testPath3() {
        // 0 -- 1 -- 2, w = {1, 2, 3}
        Tree t = new Tree(3);
        t.addEdge(0, 1);
        t.addEdge(1, 2);
        t.rooted(0);
        long[] w = { 1, 2, 3 };
        // root=0: 1 + 1*2 + 1*2*3 = 9
        // root=1: 2 + 2*1 + 2*3   = 10
        // root=2: 3 + 3*2 + 3*2*1 = 15
        RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(t, w, LONG_RING);
        assertEquals(9L,  res.reroot[0]);
        assertEquals(10L, res.reroot[1]);
        assertEquals(15L, res.reroot[2]);
        // 辺 {0,1} カット: T1={1,2}, T0={0}
        //   branch[1] = s[1 root of {1,2}] = w[1] + w[1]*w[2] = 2 + 6 = 8
        //   upper[1]  = s[0 root of {0}]   = w[0] = 1
        assertEquals(8L, res.branch[1]);
        assertEquals(1L, res.upper[1]);
        // 辺 {1,2} カット: T2={2}, T1={0,1}
        //   branch[2] = s[2 root of {2}] = w[2] = 3
        //   upper[2]  = s[1 root of {0,1}] = w[1] + w[1]*w[0] = 2 + 2 = 4
        assertEquals(3L, res.branch[2]);
        assertEquals(4L, res.upper[2]);
    }

    @Test
    public void testStar() {
        // 中心0、葉1,2,3。w = {10, 1, 2, 3}
        Tree t = new Tree(4);
        t.addEdge(0, 1);
        t.addEdge(0, 2);
        t.addEdge(0, 3);
        t.rooted(0);
        long[] w = { 10, 1, 2, 3 };
        RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(t, w, LONG_RING);
        assertEquals(70L,  res.reroot[0]);
        assertEquals(61L,  res.reroot[1]);
        assertEquals(102L, res.reroot[2]);
        assertEquals(123L, res.reroot[3]);
        // 辺 {0,2} カット: T2={2}, T0={0,1,3}
        //   branch[2] = w[2] = 2
        //   upper[2]  = s[0 root of {0,1,3}] = w[0] + w[0]*w[1] + w[0]*w[3] = 10+10+30 = 50
        assertEquals(2L,  res.branch[2]);
        assertEquals(50L, res.upper[2]);
    }

    @Test
    public void testRandomAgainstBruteForce() {
        Random rnd = new Random(42);
        for (int n = 1; n <= 12; n++) {
            for (int tc = 0; tc < 200; tc++) {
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

                RerootResult<Long> res = TreeRerootdpFactory.sumPathWeights(t, w, LONG_RING);

                // reroot の検証
                for (int r = 0; r < n; r++) {
                    long expected = bruteForceF(n, edges, w, r);
                    assertEquals(expected, res.reroot[r],
                        "reroot n=" + n + " tc=" + tc + " r=" + r);
                }

                // branch[v] と upper[v] の検証（根以外の各頂点 v について辺 {parent[v],v} カット）
                for (int v = 1; v < n; v++) {
                    int u = t.parent(v);

                    // Tv 側: v を根とする部分木の頂点集合を BFS で列挙
                    List<int[]> edgesTv = subtreeEdges(t, v, edges);
                    int szTv = edgesTv.size() + 1;
                    long[] wTv = new long[szTv];
                    int[] idTv = subtreeVertices(t, v);
                    for (int i = 0; i < szTv; i++) wTv[i] = w[idTv[i]];
                    List<int[]> edgesTvLocal = remap(edgesTv, idTv, szTv);
                    int vLocal = indexOf(idTv, v);
                    assertEquals(bruteForceF(szTv, edgesTvLocal, wTv, vLocal), res.branch[v],
                        "branch n=" + n + " tc=" + tc + " v=" + v);

                    // Tu 側: v の部分木を除いた残りの頂点集合
                    List<int[]> edgesTu = complementEdges(t, v, edges);
                    int szTu = edgesTu.size() + 1;
                    long[] wTu = new long[szTu];
                    int[] idTu = complementVertices(t, v, n);
                    for (int i = 0; i < szTu; i++) wTu[i] = w[idTu[i]];
                    List<int[]> edgesTuLocal = remap(edgesTu, idTu, szTu);
                    int uLocal = indexOf(idTu, u);
                    assertEquals(bruteForceF(szTu, edgesTuLocal, wTu, uLocal), res.upper[v],
                        "upper n=" + n + " tc=" + tc + " v=" + v);
                }
            }
        }
    }

    // --- ブルートフォース用ユーティリティ ---

    /** v の部分木の頂点配列（元のインデックス）を BFS で返す */
    private int[] subtreeVertices(Tree t, int v) {
        List<Integer> list = new ArrayList<>();
        Queue<Integer> q = new ArrayDeque<>();
        q.add(v);
        while (!q.isEmpty()) {
            int x = q.poll();
            list.add(x);
            for (int c : t.childs[x]) q.add(c);
        }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    /** v の部分木内の辺リスト（元のインデックス） */
    private List<int[]> subtreeEdges(Tree t, int v, List<int[]> allEdges) {
        int[] verts = subtreeVertices(t, v);
        boolean[] inSubtree = new boolean[t.N];
        for (int x : verts) inSubtree[x] = true;
        List<int[]> res = new ArrayList<>();
        for (int[] e : allEdges) {
            if (inSubtree[e[0]] && inSubtree[e[1]]) res.add(e);
        }
        return res;
    }

    /** v の部分木を除いた頂点配列（元のインデックス） */
    private int[] complementVertices(Tree t, int v, int n) {
        int[] sub = subtreeVertices(t, v);
        boolean[] inSubtree = new boolean[n];
        for (int x : sub) inSubtree[x] = true;
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) if (!inSubtree[i]) list.add(i);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    /** v の部分木を除いた辺リスト（元のインデックス） */
    private List<int[]> complementEdges(Tree t, int v, List<int[]> allEdges) {
        int[] sub = subtreeVertices(t, v);
        boolean[] inSubtree = new boolean[t.N];
        for (int x : sub) inSubtree[x] = true;
        List<int[]> res = new ArrayList<>();
        for (int[] e : allEdges) {
            if (!inSubtree[e[0]] && !inSubtree[e[1]]) res.add(e);
        }
        return res;
    }

    /** 元のインデックスから局所インデックスへ辺リストを変換する */
    private List<int[]> remap(List<int[]> edges, int[] ids, int sz) {
        int[] inv = new int[/* max id */ Arrays.stream(ids).max().orElse(0) + 1];
        for (int i = 0; i < sz; i++) inv[ids[i]] = i;
        List<int[]> res = new ArrayList<>();
        for (int[] e : edges) res.add(new int[]{ inv[e[0]], inv[e[1]] });
        return res;
    }

    private int indexOf(int[] arr, int val) {
        for (int i = 0; i < arr.length; i++) if (arr[i] == val) return i;
        throw new AssertionError("not found: " + val);
    }
}
