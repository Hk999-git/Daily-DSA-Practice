import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Day 08 | 2027-01-01 | Longest Substring Without Repeated Characters | Medium
 * Topics: strings, sliding window, hash maps
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Given a non-null string, return the length of its longest
 * contiguous substring containing no repeated Unicode code points.
 * Count code points rather than UTF-16 code units; the empty string
 * has answer zero.
 *
 * Approach: Move a sliding window through the string. Remember the most
 * recent code-point index of each character. When a repeated character
 * appears inside the current window, advance the left boundary past its
 * previous occurrence. Never move the left boundary backwards.
 *
 * Time: O(n) expected, where n is the number of code points.
 * Auxiliary space: O(min(n, U)), where U is the alphabet size.
 *
 * Run with Java 21: java LongestUniqueSubstring.java
 */
public class LongestUniqueSubstring {
    public static int longestLength(String input) {
        Map<Integer, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int right = 0;
        int best = 0;

        for (int offset = 0; offset < input.length(); ) {
            int codePoint = input.codePointAt(offset);
            Integer previous = lastSeen.put(codePoint, right);
            if (previous != null) {
                left = Math.max(left, previous + 1);
            }
            best = Math.max(best, right - left + 1);
            offset += Character.charCount(codePoint);
            right++;
        }
        return best;
    }

    private static void check(String input, int expected) {
        int actual = longestLength(input);
        if (actual != expected) {
            throw new AssertionError("Expected " + expected + ", got " + actual
                + " for input: " + input);
        }
    }

    // Independent quadratic reference, used only for small test strings.
    private static int bruteForce(String input) {
        int[] points = input.codePoints().toArray();
        int best = 0;
        for (int start = 0; start < points.length; start++) {
            Set<Integer> seen = new HashSet<>();
            for (int end = start; end < points.length; end++) {
                if (!seen.add(points[end])) {
                    break;
                }
                best = Math.max(best, end - start + 1);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check("", 0);
        check("a", 1);
        check("abcabcbb", 3);
        check("bbbb", 1);
        check("pwwkew", 3);
        check("abba", 2);
        check("abcdef", 6);
        check("a b a", 3);
        check("a😀b😀c", 3);
        check("😀😃😀", 2);

        Random random = new Random(20270101);
        int[] alphabet = {'a', 'b', 'c', ' ', 'é', 0x1F600, 0x1F603};
        for (int i = 0; i < 500; i++) {
            StringBuilder builder = new StringBuilder();
            int length = random.nextInt(61);
            for (int j = 0; j < length; j++) {
                builder.appendCodePoint(alphabet[random.nextInt(alphabet.length)]);
            }
            String input = builder.toString();
            check(input, bruteForce(input));
        }

        check("abcdefghij".repeat(10_000), 10);
        System.out.println("All 511 tests passed.");
    }
}
