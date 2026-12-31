import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.Random;

/**
 * Day 07 | 2026-12-31 | Count Connected Components | Medium
 * Topics: undirected graphs, disjoint-set union (union-find)
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: A graph has n vertices numbered 0 through n-1 and an array
 * of undirected edges, each represented by two valid vertex indices.
 * Return the number of connected components, including isolated vertices.
 * Assume n >= 0 and a non-null edge array. Self-loops and repeated edges
 * are allowed and do not affect the component count.
 *
 * Approach: Initially every vertex forms its own component. For each
 * edge, merge the two components if their roots differ. Keep a running
 * count, decrementing it only on a successful merge. Union by size and
 * path halving keep the disjoint-set trees shallow.
 *
 * Time: O(n + m * alpha(n)) amortized for n vertices and m edges,
 * where alpha is the inverse Ackermann function.
 * Auxiliary space: O(n).
 *
 * Run with Java 21: java CountConnectedComponents.java
 */
public class CountConnectedComponents {
    private static final class DisjointSet {
        private final int[] parent;
        private final int[] size;

        DisjointSet(int n) {
            parent = new int[n];
            size = new int[n];
            Arrays.fill(size, 1);
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int vertex) {
            while (vertex != parent[vertex]) {
                parent[vertex] = parent[parent[vertex]];
                vertex = parent[vertex];
            }
            return vertex;
        }

        boolean union(int a, int b) {
            int rootA = find(a);
            int rootB = find(b);
            if (rootA == rootB) {
                return false;
            }
            if (size[rootA] < size[rootB]) {
                int temporary = rootA;
                rootA = rootB;
                rootB = temporary;
            }
            parent[rootB] = rootA;
            size[rootA] += size[rootB];
            return true;
        }
    }

    public static int countComponents(int n, int[][] edges) {
        DisjointSet sets = new DisjointSet(n);
        int components = n;
        for (int[] edge : edges) {
            if (sets.union(edge[0], edge[1])) {
                components--;
            }
        }
        return components;
    }

    private static void check(int n, int[][] edges, int expected) {
        int actual = countComponents(n, edges);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual
                + " for n=" + n + ", edges=" + Arrays.deepToString(edges));
        }
    }

    // Independent BFS reference using an adjacency matrix for small graphs.
    private static int bfsReference(int n, int[][] edges) {
        boolean[][] adjacent = new boolean[n][n];
        for (int[] edge : edges) {
            adjacent[edge[0]][edge[1]] = true;
            adjacent[edge[1]][edge[0]] = true;
        }
        boolean[] visited = new boolean[n];
        int components = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        for (int start = 0; start < n; start++) {
            if (visited[start]) {
                continue;
            }
            components++;
            visited[start] = true;
            queue.addLast(start);
            while (!queue.isEmpty()) {
                int current = queue.removeFirst();
                for (int next = 0; next < n; next++) {
                    if (adjacent[current][next] && !visited[next]) {
                        visited[next] = true;
                        queue.addLast(next);
                    }
                }
            }
        }
        return components;
    }

    public static void main(String[] args) {
        check(0, new int[][]{}, 0);
        check(1, new int[][]{}, 1);
        check(5, new int[][]{}, 5);
        check(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}, 2);
        check(4, new int[][]{{0, 1}, {1, 2}, {2, 3}}, 1);
        check(4, new int[][]{{0, 1}, {1, 2}, {2, 0}}, 2);
        check(3, new int[][]{{0, 0}, {0, 1}, {1, 0}, {0, 1}}, 2);

        Random random = new Random(31);
        for (int i = 0; i < 500; i++) {
            int n = random.nextInt(31);
            int m = n == 0 ? 0 : random.nextInt(101);
            int[][] edges = new int[m][2];
            for (int j = 0; j < m; j++) {
                edges[j][0] = random.nextInt(n);
                edges[j][1] = random.nextInt(n);
            }
            check(n, edges, bfsReference(n, edges));
        }

        int n = 100_000;
        int[][] chain = new int[n - 1][2];
        for (int i = 0; i < chain.length; i++) {
            chain[i][0] = i;
            chain[i][1] = i + 1;
        }
        check(n, chain, 1);

        System.out.println("All 508 tests passed.");
    }
}
