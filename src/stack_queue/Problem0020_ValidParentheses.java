package stack_queue;

import java.util.*;

/**
 * LeetCode 20: Valid Parentheses
 * Category: Stack & Queue
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * We repeatedly scan the string and replace adjacent matching pairs: "()", "[]", and "{}" with an empty string.
 * We repeat this replacement in a loop until the string no longer contains any of the matching pairs.
 * If the final string is empty, it is valid; otherwise, it is invalid. This is slow due to repeatedly creating
 * and scanning new string objects.
 *
 * Optimal Algorithm:
 * We use a stack to keep track of the opening brackets. As we traverse the string:
 * - If we encounter an opening bracket, we push its corresponding closing bracket onto the stack.
 * - If we encounter a closing bracket, we check if the stack is empty or if the popped top element does not match
 *   the current character. If either is true, the string is invalid.
 * - After processing all characters, the string is valid if and only if the stack is empty.
 */
public class Problem0020_ValidParentheses {

    /**
     * Brute Force Approach: Loop and replace substring pairs.
     * Time Complexity: O(N^2) where N is the length of the string.
     * Space Complexity: O(N) to store intermediate string copies during replacement.
     */
    public boolean isValidBruteForce(String s) {
        int len;
        do {
            len = s.length();
            s = s.replace("()", "")
                 .replace("[]", "")
                 .replace("{}", "");
        } while (s.length() < len);

        return s.isEmpty();
    }

    /**
     * Optimal Approach: Single-pass stack matching.
     * Time Complexity: O(N) where N is the length of the string.
     * Space Complexity: O(N) for the stack.
     */
    public boolean isValidOptimal(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(')');
            } else if (c == '[') {
                stack.push(']');
            } else if (c == '{') {
                stack.push('}');
            } else if (stack.isEmpty() || stack.pop() != c) {
                return false;
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Problem0020_ValidParentheses solver = new Problem0020_ValidParentheses();

        String s1 = "()[]{}";
        String s2 = "([)]";

        System.out.println("Valid Parentheses Test Case:");
        System.out.println("String 1: " + s1);
        System.out.println("String 2: " + s2);

        System.out.println("\n--- Brute Force ---");
        System.out.println("s1 valid? " + solver.isValidBruteForce(s1));
        System.out.println("s2 valid? " + solver.isValidBruteForce(s2));

        System.out.println("\n--- Optimal ---");
        System.out.println("s1 valid? " + solver.isValidOptimal(s1));
        System.out.println("s2 valid? " + solver.isValidOptimal(s2));
    }
}
