import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Day 02 | 2026-12-26 | Valid Brackets | Easy
 * Topics: strings, stacks
 *
 * AI-generated reference solution for independent interview practice.
 *
 * Problem: Decide whether a non-null string of bracket characters is
 * balanced. Every opening bracket must be closed by its matching type,
 * and inner pairs must close before outer pairs. The empty string is
 * balanced. Any character other than (, ), [, ], { or } is invalid.
 *
 * Approach: Push the expected closing bracket whenever an opening bracket
 * appears. For each closing bracket, check that it matches the top of
 * the stack. A mismatch or an empty stack means the string is invalid.
 * After the scan, the stack must be empty.
 *
 * Time: O(n) for a string of length n.
 * Auxiliary space: O(n) in the worst case, with n unmatched openings.
 *
 * Run with Java 21: java ValidBrackets.java
 */
public class ValidBrackets {
    public static boolean isBalanced(String brackets) {
        Deque<Character> expected = new ArrayDeque<>();

        for (int i = 0; i < brackets.length(); i++) {
            char current = brackets.charAt(i);
            switch (current) {
                case '(' -> expected.push(')');
                case '[' -> expected.push(']');
                case '{' -> expected.push('}');
                case ')', ']', '}' -> {
                    if (expected.isEmpty() || expected.pop() != current) {
                        return false;
                    }
                }
                default -> {
                    return false;
                }
            }
        }
        return expected.isEmpty();
    }

    private static void check(String input, boolean expected) {
        boolean actual = isBalanced(input);
        if (actual != expected) {
            throw new AssertionError(
                "Input: " + input + ", expected: " + expected + ", got: " + actual
            );
        }
    }

    public static void main(String[] args) {
        check("", true);
        check("()", true);
        check("()[]{}", true);
        check("{[()]}", true);
        check("([]){}", true);
        check("([)]", false);
        check("(]", false);
        check("(", false);
        check("]", false);
        check("())", false);
        check("()x", false);
        check("(".repeat(10_000) + ")".repeat(10_000), true);
        System.out.println("All 12 tests passed.");
    }
}
