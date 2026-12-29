import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Random;

/**
 * Day 05 | 2026-12-29 | Binary Tree Level Order Traversal | Medium
 * Topics: trees, queues, breadth-first search (BFS)
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given the root of a finite binary tree, return its values grouped
 * by depth, starting at the root. Within each level, visit nodes left to right.
 * An empty tree produces an empty list. The tree must not be modified.
 *
 * Approach: Use a FIFO queue. At the beginning of each iteration, save the
 * queue size, which equals the number of nodes at the current depth.
 * Process exactly that many nodes and enqueue their non-null children.
 * After those nodes are processed, the queue contains the next level.
 *
 * Time: O(n), where n is the number of nodes.
 * Auxiliary space: O(w), where w is the maximum tree width.
 * The returned result itself requires O(n) space.
 *
 * Run with Java 21: java BinaryTreeLevelOrder.java
 */
public class BinaryTreeLevelOrder {
    public static final class Node {
        public final int value;
        public final Node left;
        public final Node right;

        public Node(int value) {
            this(value, null, null);
        }

        public Node(int value, Node left, Node right) {
            this.value = value;
            this.left = left;
            this.right = right;
        }
    }

    public static List<List<Integer>> levelOrder(Node root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }

        Deque<Node> queue = new ArrayDeque<>();
        queue.addLast(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);

            for (int i = 0; i < levelSize; i++) {
                Node node = queue.removeFirst();
                level.add(node.value);
                if (node.left != null) {
                    queue.addLast(node.left);
                }
                if (node.right != null) {
                    queue.addLast(node.right);
                }
            }

            result.add(level);
        }
        return result;
    }

    private static void check(Node root, List<List<Integer>> expected) {
        List<List<Integer>> actual = levelOrder(root);
        if (!actual.equals(expected)) {
            throw new AssertionError("Expected " + expected + ", got " + actual);
        }
    }

    // Independent depth-first reference for testing small trees.
    private static void depthFirst(Node node, int depth, List<List<Integer>> levels) {
        if (node == null) {
            return;
        }
        if (depth == levels.size()) {
            levels.add(new ArrayList<>());
        }
        levels.get(depth).add(node.value);
        depthFirst(node.left, depth + 1, levels);
        depthFirst(node.right, depth + 1, levels);
    }

    private static Node randomTree(Random random, int remainingDepth) {
        if (remainingDepth == 0 || random.nextInt(4) == 0) {
            return null;
        }
        return new Node(random.nextInt(21) - 10,
            randomTree(random, remainingDepth - 1),
            randomTree(random, remainingDepth - 1));
    }

    public static void main(String[] args) {
        check(null, List.of());
        check(new Node(7), List.of(List.of(7)));
        check(new Node(3, new Node(9), new Node(20, new Node(15), new Node(7))),
            List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        check(new Node(1, new Node(2, new Node(3), null), null),
            List.of(List.of(1), List.of(2), List.of(3)));
        check(new Node(1, null, new Node(2, null, new Node(3))),
            List.of(List.of(1), List.of(2), List.of(3)));
        check(new Node(5, new Node(5), new Node(5)),
            List.of(List.of(5), List.of(5, 5)));
        check(new Node(0, new Node(-1, null, new Node(4)),
            new Node(2, new Node(-3), null)),
            List.of(List.of(0), List.of(-1, 2), List.of(4, -3)));

        Random random = new Random(29);
        for (int i = 0; i < 500; i++) {
            Node root = randomTree(random, 8);
            List<List<Integer>> reference = new ArrayList<>();
            depthFirst(root, 0, reference);
            check(root, reference);
        }

        // Iterative BFS must also handle a deeply skewed tree.
        Node chain = null;
        List<List<Integer>> expected = new ArrayList<>();
        for (int i = 9_999; i >= 0; i--) {
            chain = new Node(i, chain, null);
        }
        for (int i = 0; i < 10_000; i++) {
            expected.add(List.of(i));
        }
        check(chain, expected);

        System.out.println("All 508 tests passed.");
    }
}
