import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Day 01 | 2026-12-25 | Two Sum | Easy
 * Topics: arrays, hash maps
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given an integer array and an integer target, return the indices
 * of any two distinct elements whose mathematical sum equals the target.
 * Return an empty array if no such pair exists. The input is not modified.
 *
 * Approach: Scan left to right, storing previously encountered values and
 * their indices in a hash map. At each position, look for the complement
 * (target - current value) before inserting the current value. This ensures
 * we never use the same position twice. Compute the complement using long
 * arithmetic to avoid overflow at the boundaries of the int range.
 *
 * Time: O(n) expected, assuming amortized constant-time hash map operations.
 * Auxiliary space: O(n) for the hash map.
 *
 * Run with Java 21: java TwoSum.java
 */
public class TwoSum {
    public static int[] findPair(int[] numbers, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < numbers.length; i++) {
            long complement = (long) target - numbers[i];
            if (complement >= Integer.MIN_VALUE && complement <= Integer.MAX_VALUE) {
                Integer previousIndex = seen.get((int) complement);
                if (previousIndex != null) {
                    return new int[]{previousIndex, i};
                }
            }
            seen.putIfAbsent(numbers[i], i);
        }

        return new int[0];
    }

    private static void check(int[] numbers, int target, boolean pairExpected) {
        int[] original = numbers.clone();
        int[] result = findPair(numbers, target);
        if (!Arrays.equals(original, numbers)) {
            throw new AssertionError("Input was modified");
        }
        if (!pairExpected) {
            if (result.length != 0) {
                throw new AssertionError("Expected no pair");
            }
            return;
        }
        if (result.length != 2 || result[0] < 0 || result[1] < 0
                || result[0] >= numbers.length || result[1] >= numbers.length
                || result[0] == result[1]
                || (long) numbers[result[0]] + numbers[result[1]] != target) {
            throw new AssertionError("Invalid pair: " + Arrays.toString(result));
        }
    }

    public static void main(String[] args) {
        check(new int[]{2, 7, 11, 15}, 9, true);
        check(new int[]{3, 3}, 6, true);
        check(new int[]{-3, 4, 3, 90}, 0, true);
        check(new int[]{1, 2, 3}, 10, false);
        check(new int[]{5}, 10, false);
        check(new int[]{}, 0, false);
        check(new int[]{Integer.MAX_VALUE, 1}, Integer.MIN_VALUE, false);
        check(new int[]{Integer.MIN_VALUE, Integer.MAX_VALUE}, -1, true);
        check(new int[]{0, 0, 0}, 0, true);
        System.out.println("All 9 tests passed.");
    }
}
