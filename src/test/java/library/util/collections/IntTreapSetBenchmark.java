package library.util.collections;

import java.util.Random;
import java.util.TreeSet;

/** IntTreapSet と TreeSet<Integer> の簡易マイクロベンチマーク。 */
public class IntTreapSetBenchmark {
    private static volatile long blackhole;

    public static void main(String[] args) {
        int operations = args.length == 0 ? 2_000_000 : Integer.parseInt(args[0]);
        int[] sizes = {1_000, 100_000};
        int warmupRounds = 3;
        int measuredRounds = 5;
        System.out.println("operations=" + operations + ", warmup=" + warmupRounds + ", rounds=" + measuredRounds);
        for (int size : sizes) {
            int[] initial = new int[size];
            for (int i = 0; i < size; i++) initial[i] = i * 2;
            int[] keys = new int[operations];
            Random random = new Random(42);
            for (int i = 0; i < operations; i++) keys[i] = random.nextInt(size * 4);
            for (int round = 0; round < warmupRounds + measuredRounds; round++) {
                boolean treapFirst = (round & 1) == 0;
                long treapNanos = treapFirst ? runTreap(initial, keys) : 0;
                long treeSetNanos = treapFirst ? 0 : runTreeSet(initial, keys);
                long minimalTreapNanos = treapFirst ? runMinimalTreap(initial, keys) : 0;
                if (treapFirst) treeSetNanos = runTreeSet(initial, keys);
                else {
                    treapNanos = runTreap(initial, keys);
                    minimalTreapNanos = runMinimalTreap(initial, keys);
                }
                if (round >= warmupRounds) {
                    System.out.printf("N=%d round=%d IntTreapSet=%.3f ms minimalTreap=%.3f ms TreeSet<Integer>=%.3f ms%n",
                            size, round - warmupRounds + 1, treapNanos / 1e6, minimalTreapNanos / 1e6,
                            treeSetNanos / 1e6);
                }
            }
        }
        System.out.println("checksum=" + blackhole);
    }

    private static long runTreap(int[] initial, int[] keys) {
        IntTreapSet set = new IntTreapSet();
        for (int key : initial) set.add(key);
        long sum = 0;
        long start = System.nanoTime();
        for (int key : keys) {
            if (set.contains(key)) set.remove(key);
            else set.add(key);
            Integer lower = set.lower(key);
            Integer higher = set.higher(key);
            sum += (lower == null ? 0 : lower) + (higher == null ? 0 : higher);
        }
        long elapsed = System.nanoTime() - start;
        blackhole ^= sum + set.size();
        return elapsed;
    }

    private static long runTreeSet(int[] initial, int[] keys) {
        TreeSet<Integer> set = new TreeSet<>();
        for (int key : initial) set.add(key);
        long sum = 0;
        long start = System.nanoTime();
        for (int key : keys) {
            if (set.contains(key)) set.remove(key);
            else set.add(key);
            Integer lower = set.lower(key);
            Integer higher = set.higher(key);
            sum += (lower == null ? 0 : lower) + (higher == null ? 0 : higher);
        }
        long elapsed = System.nanoTime() - start;
        blackhole ^= sum + set.size();
        return elapsed;
    }

    private static long runMinimalTreap(int[] initial, int[] keys) {
        MinimalTreapSet set = new MinimalTreapSet();
        for (int key : initial) set.add(key);
        long sum = 0;
        long start = System.nanoTime();
        for (int key : keys) {
            if (set.contains(key)) set.remove(key);
            else set.add(key);
            int lower = set.lower(key);
            int higher = set.higher(key);
            sum += lower + higher;
        }
        long elapsed = System.nanoTime() - start;
        blackhole ^= sum + set.size;
        return elapsed;
    }

    /** size を持たず、contains/add/remove/lower/higher のみを提供する比較用 Treap。 */
    private static final class MinimalTreapSet {
        private static final Random PRIORITIES = new Random(7);
        private Node root;
        private int size;

        private static final class Node {
            final int key;
            final int priority;
            Node left;
            Node right;

            Node(int key) {
                this.key = key;
                this.priority = PRIORITIES.nextInt();
            }
        }

        /** @complexity O(log N) expected */
        // 未テスト
        void add(int key) {
            root = insert(root, key);
        }

        private Node insert(Node node, int key) {
            if (node == null) {
                size++;
                return new Node(key);
            }
            if (key < node.key) {
                node.left = insert(node.left, key);
                if (node.left.priority > node.priority) node = rotateRight(node);
            } else if (key > node.key) {
                node.right = insert(node.right, key);
                if (node.right.priority > node.priority) node = rotateLeft(node);
            }
            return node;
        }

        /** @complexity O(log N) expected */
        // 未テスト
        boolean contains(int key) {
            Node node = root;
            while (node != null && node.key != key) node = key < node.key ? node.left : node.right;
            return node != null;
        }

        /** @complexity O(log N) expected */
        // 未テスト
        void remove(int key) {
            root = erase(root, key);
        }

        private Node erase(Node node, int key) {
            if (node == null) return null;
            if (key < node.key) node.left = erase(node.left, key);
            else if (key > node.key) node.right = erase(node.right, key);
            else {
                if (node.left == null) {
                    size--;
                    return node.right;
                }
                if (node.right == null) {
                    size--;
                    return node.left;
                }
                if (node.left.priority > node.right.priority) {
                    node = rotateRight(node);
                    node.right = erase(node.right, key);
                } else {
                    node = rotateLeft(node);
                    node.left = erase(node.left, key);
                }
            }
            return node;
        }

        /** @complexity O(log N) expected */
        // 未テスト
        int lower(int key) {
            int result = 0;
            Node node = root;
            while (node != null) {
                if (node.key < key) {
                    result = node.key;
                    node = node.right;
                } else node = node.left;
            }
            return result;
        }

        /** @complexity O(log N) expected */
        // 未テスト
        int higher(int key) {
            int result = 0;
            Node node = root;
            while (node != null) {
                if (node.key > key) {
                    result = node.key;
                    node = node.left;
                } else node = node.right;
            }
            return result;
        }

        private Node rotateRight(Node node) {
            Node top = node.left;
            node.left = top.right;
            top.right = node;
            return top;
        }

        private Node rotateLeft(Node node) {
            Node top = node.right;
            node.right = top.left;
            top.left = node;
            return top;
        }
    }
}
