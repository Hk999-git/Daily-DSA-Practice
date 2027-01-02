import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Random;

/**
 * Day 09 | 2027-01-02 | Kth Largest Element in an Array | Medium
 * Topics: heaps, priority queues, arrays
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given a non-null integer array and an integer k, return
 * the kth largest element in descending sorted order. Duplicates
 * occupy separate positions. The array must remain unchanged.
 * Throw IllegalArgumentException unless 1 <= k <= array length.
 *
 * Approach: Maintain a min-heap of at most k elements. Once it is full,
 * replace its smallest element only when the next value is larger.
 * The heap therefore retains the k largest values seen so far, and
 * its root is the kth largest after the scan.
 *
 * Time: O(n log(k + 1)), including the case k = 1.
 * Auxiliary space: O(k).
 *
 * Run with Java 21: java KthLargestElement.java
 */
public class KthLargestElement {
    public static int kthLargest(int[] numbers, int k) {
        if (k < 1 || k > numbers.length) {
            throw new IllegalArgumentException("k must be between 1 and array length");
        }

        PriorityQueue<Integer> largest = new PriorityQueue<>();
        for (int value : numbers) {
            if (largest.size() < k) {
                largest.offer(value);
            } else if (value > largest.peek()) {
                largest.poll();
                largest.offer(value);
            }
        }
        return largest.peek();
    }

    private static void check(int[] numbers, int k, int expected) {
        int[] original = numbers.clone();
        int actual = kthLargest(numbers, k);
        if (actual != expected || !Arrays.equals(original, numbers)) {
            throw new AssertionError("Input: " + Arrays.toString(original)
                + ", k=" + k + ", expected: " + expected + ", got: " + actual);
        }
    }

    private static void checkInvalid(int[] numbers, int k) {
        try {
            kthLargest(numbers, k);
        } catch (IllegalArgumentException expected) {
            return;
        }
        throw new AssertionError("Invalid k should throw IllegalArgumentException");
    }

    private static int sortedReference(int[] numbers, int k) {
        int[] copy = numbers.clone();
        Arrays.sort(copy);
        return copy[copy.length - k];
    }

    public static void main(String[] args) {
        check(new int[]{3, 2, 1, 5, 6, 4}, 2, 5);
        check(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4, 4);
        check(new int[]{9}, 1, 9);
        check(new int[]{4, 4, 4}, 2, 4);
        check(new int[]{-5, -2, -8}, 2, -5);
        check(new int[]{1, 2, 3, 4}, 1, 4);
        check(new int[]{4, 3, 2, 1}, 4, 1);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, 2, Integer.MIN_VALUE);
        checkInvalid(new int[]{1, 2}, 0);
        checkInvalid(new int[]{1, 2}, 3);
        checkInvalid(new int[]{}, 1);

        Random random = new Random(20270102);
        for (int i = 0; i < 500; i++) {
            int[] numbers = new int[1 + random.nextInt(100)];
            for (int j = 0; j < numbers.length; j++) {
                numbers[j] = random.nextInt(101) - 50;
            }
            int k = 1 + random.nextInt(numbers.length);
            check(numbers, k, sortedReference(numbers, k));
        }

        int[] large = new int[100_000];
        for (int i = 0; i < large.length; i++) {
            large[i] = i;
        }
        check(large, 100, 99_900);

        System.out.println("All 512 tests passed.");
    }
}
