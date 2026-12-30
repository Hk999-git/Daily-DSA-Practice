import java.util.Arrays;
import java.util.Random;

/**
 * Day 06 | 2026-12-30 | Maximum Non-Adjacent Sum | Medium
 * Topics: dynamic programming, arrays
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given a non-null integer array, select any subset of positions
 * such that no two selected positions are adjacent. Return the largest
 * possible sum as a long. Selecting nothing is permitted, so an empty
 * array or an array containing only negative values returns zero.
 *
 * Approach: For each position, choose between skipping the current value
 * (best sum through the previous position) and taking it (current value
 * plus the best sum ending at least two positions earlier).
 * The recurrence needs only two previous states, so no DP array is needed.
 *
 * Time: O(n).
 * Auxiliary space: O(1).
 *
 * Run with Java 21: java MaximumNonAdjacentSum.java
 */
public class MaximumNonAdjacentSum {
    public static long maxSum(int[] values) {
        long twoBack = 0;
        long oneBack = 0;

        for (int value : values) {
            long take = twoBack + value;
            long skip = oneBack;
            long current = Math.max(take, skip);
            twoBack = oneBack;
            oneBack = current;
        }
        return oneBack;
    }

    private static void check(int[] values, long expected) {
        int[] original = values.clone();
        long actual = maxSum(values);
        if (actual != expected || !Arrays.equals(original, values)) {
            throw new AssertionError("Input: " + Arrays.toString(original)
                + ", expected: " + expected + ", got: " + actual);
        }
    }

    // Exhaustive subset enumeration, used only for small test inputs.
    private static long bruteForce(int[] values) {
        long best = 0;
        int limit = 1 << values.length;
        for (int mask = 0; mask < limit; mask++) {
            if ((mask & (mask << 1)) != 0) {
                continue;
            }
            long sum = 0;
            for (int i = 0; i < values.length; i++) {
                if ((mask & (1 << i)) != 0) {
                    sum += values[i];
                }
            }
            best = Math.max(best, sum);
        }
        return best;
    }

    public static void main(String[] args) {
        check(new int[]{}, 0);
        check(new int[]{7}, 7);
        check(new int[]{-7}, 0);
        check(new int[]{2, 7, 9, 3, 1}, 12);
        check(new int[]{2, 1, 1, 2}, 4);
        check(new int[]{-5, -2, -3}, 0);
        check(new int[]{5, -20, 6}, 11);
        check(new int[]{Integer.MAX_VALUE, 0, Integer.MAX_VALUE}, 4_294_967_294L);
        check(new int[]{0, 0, 0, 0}, 0);

        Random random = new Random(30);
        for (int i = 0; i < 500; i++) {
            int[] values = new int[random.nextInt(13)];
            for (int j = 0; j < values.length; j++) {
                values[j] = random.nextInt(41) - 20;
            }
            check(values, bruteForce(values));
        }

        int[] large = new int[100_000];
        Arrays.fill(large, 2);
        check(large, 100_000);

        System.out.println("All 510 tests passed.");
    }
}
