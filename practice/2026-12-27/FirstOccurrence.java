import java.util.Arrays;
import java.util.Random;

/**
 * Day 03 | 2026-12-27 | First Occurrence in a Sorted Array | Easy
 * Topics: binary search, sorted arrays
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given a non-null integer array sorted in non-decreasing order
 * and a target integer, return the index of its first occurrence, or -1
 * if the target is absent. Do not modify the array.
 *
 * Approach: Binary-search for the lower bound (the first element greater
 * than or equal to the target). Maintain a half-open interval [low, high).
 * If the middle element is smaller than the target, discard it and all
 * preceding elements. Otherwise, retain the left half, including the
 * possibility that the middle index is the answer. When low equals high,
 * check whether that index actually contains the target.
 *
 * Time: O(log n) for n > 0, and O(1) for an empty array.
 * Auxiliary space: O(1).
 *
 * Run with Java 21: java FirstOccurrence.java
 */
public class FirstOccurrence {
    public static int findFirst(int[] numbers, int target) {
        int low = 0;
        int high = numbers.length;

        while (low < high) {
            int mid = low + (high - low) / 2;
            if (numbers[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low < numbers.length && numbers[low] == target ? low : -1;
    }

    private static void check(int[] numbers, int target, int expected) {
        int[] original = numbers.clone();
        int result = findFirst(numbers, target);
        if (result != expected || !Arrays.equals(original, numbers)) {
            throw new AssertionError(
                "Input: " + Arrays.toString(original) + ", target: " + target
                    + ", expected: " + expected + ", got: " + result
            );
        }
    }

    private static int linearReference(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 2, 2, 5}, 2, 1);
        check(new int[]{}, 3, -1);
        check(new int[]{4}, 4, 0);
        check(new int[]{4}, 3, -1);
        check(new int[]{7, 7, 7}, 7, 0);
        check(new int[]{1, 3, 5}, 4, -1);
        check(new int[]{1, 3, 5}, 0, -1);
        check(new int[]{1, 3, 5}, 6, -1);
        check(new int[]{1, 3, 5}, 5, 2);
        check(new int[]{Integer.MIN_VALUE, -1, 0, Integer.MAX_VALUE}, Integer.MAX_VALUE, 3);

        Random random = new Random(27);
        for (int i = 0; i < 1_000; i++) {
            int[] numbers = new int[random.nextInt(101)];
            for (int j = 0; j < numbers.length; j++) {
                numbers[j] = random.nextInt(41) - 20;
            }
            Arrays.sort(numbers);
            int target = random.nextInt(51) - 25;
            check(numbers, target, linearReference(numbers, target));
        }
        System.out.println("All 1,010 tests passed.");
    }
}
