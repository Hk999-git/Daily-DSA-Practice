import java.util.Random;

/**
 * Day 04 | 2026-12-28 | Reverse a Singly Linked List | Easy
 * Topics: linked lists, pointer manipulation
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given the head of a finite, acyclic singly linked list, reverse
 * its links in place and return the new head. Preserve the existing nodes
 * and their values; an empty list returns null.
 *
 * Approach: Keep three references: previous, current, and next. Save the
 * next node before reversing the current node's link, then advance both
 * previous and current. At the end, previous is the new head.
 *
 * Invariant: previous heads the reversed prefix and current heads the
 * unprocessed suffix.
 *
 * Time: O(n) for n nodes.
 * Auxiliary space: O(1); no new list nodes are allocated by reverse().
 *
 * Run with Java 21: java ReverseLinkedList.java
 */
public class ReverseLinkedList {
    public static final class Node {
        public final int value;
        public Node next;

        public Node(int value) {
            this.value = value;
        }
    }

    public static Node reverse(Node head) {
        Node previous = null;
        Node current = head;

        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    private static void check(int... values) {
        Node[] nodes = new Node[values.length];
        for (int i = 0; i < values.length; i++) {
            nodes[i] = new Node(values[i]);
            if (i > 0) {
                nodes[i - 1].next = nodes[i];
            }
        }

        Node head = nodes.length == 0 ? null : nodes[0];
        Node reversed = reverse(head);
        Node current = reversed;

        // Verify the exact original node identities, not just their values.
        for (int i = nodes.length - 1; i >= 0; i--) {
            if (current != nodes[i] || current.value != values[i]) {
                throw new AssertionError("Wrong node at reversed position " + i);
            }
            current = current.next;
        }
        if (current != null) {
            throw new AssertionError("Extra nodes or a cycle after reversal");
        }

        // Reversing twice must restore the original chain.
        current = reverse(reversed);
        for (int i = 0; i < nodes.length; i++) {
            if (current != nodes[i] || current.value != values[i]) {
                throw new AssertionError("Original list was not restored");
            }
            current = current.next;
        }
        if (current != null) {
            throw new AssertionError("Restored list must end at null");
        }
    }

    public static void main(String[] args) {
        check();
        check(42);
        check(1, 2);
        check(1, 2, 3, 4, 5);
        check(5, 4, 3, 2, 1);
        check(7, 7, 7);
        check(-1, 0, 1, -1);
        check(Integer.MIN_VALUE, Integer.MAX_VALUE);

        Random random = new Random(28);
        for (int i = 0; i < 500; i++) {
            int[] values = new int[random.nextInt(201)];
            for (int j = 0; j < values.length; j++) {
                values[j] = random.nextInt(21) - 10;
            }
            check(values);
        }
        check(new int[100_000]);
        System.out.println("All 509 tests passed.");
    }
}
