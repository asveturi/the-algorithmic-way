package strings;

import java.util.*;

/**
 * LeetCode 17: Letter Combinations of a Phone Number
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm (Iterative BFS using a Queue):
 * - Use a queue to build combinations iteratively.
 * - Start with an empty string in the queue.
 * - For each digit in the input digits string, dequeue all current combinations, 
 *   append each corresponding letter of the digit, and enqueue them back.
 * - Continue until all digits are processed.
 * 
 * Optimal Algorithm (Backtracking / DFS):
 * - Use recursive backtracking to traverse the decision tree.
 * - Use a StringBuilder to construct combinations and backtrack by deleting the last character.
 * - This avoids allocating many intermediate string objects, reducing memory overhead.
 */
public class Problem0017_LetterCombinationsOfAPhoneNumber {

    private static final String[] KEYPAD = {
        "",     // 0
        "",     // 1
        "abc",  // 2
        "def",  // 3
        "ghi",  // 4
        "jkl",  // 5
        "mno",  // 6
        "pqrs", // 7
        "tuv",  // 8
        "wxyz"  // 9
    };

    // Time Complexity: O(4^N * N) - where N is the length of digits. There are at most 4 choices per digit.
    // Space Complexity: O(4^N) - to store all the combinations in the queue.
    public static List<String> letterCombinationsBruteForce(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        
        Queue<String> queue = new LinkedList<>();
        queue.add("");
        
        for (int i = 0; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            String letters = KEYPAD[digit];
            int size = queue.size();
            for (int j = 0; j < size; j++) {
                String current = queue.poll();
                for (char c : letters.toCharArray()) {
                    queue.add(current + c);
                }
            }
        }
        
        while (!queue.isEmpty()) {
            result.add(queue.poll());
        }
        return result;
    }

    // Time Complexity: O(4^N * N) - backtracking makes O(4^N) calls, each taking O(N) to convert StringBuilder to String.
    // Space Complexity: O(N) - recursion stack depth is equal to the number of digits.
    public static List<String> letterCombinationsOptimal(String digits) {
        List<String> result = new ArrayList<>();
        if (digits == null || digits.length() == 0) {
            return result;
        }
        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private static void backtrack(String digits, int index, StringBuilder current, List<String> result) {
        if (index == digits.length()) {
            result.add(current.toString());
            return;
        }
        
        int digit = digits.charAt(index) - '0';
        String letters = KEYPAD[digit];
        for (int i = 0; i < letters.length(); i++) {
            current.append(letters.charAt(i));
            backtrack(digits, index + 1, current, result);
            current.deleteCharAt(current.length() - 1); // backtrack
        }
    }

    public static void main(String[] args) {
        String[] testInputs = {"23", "", "2"};
        for (String input : testInputs) {
            System.out.println("Input: \"" + input + "\"");
            System.out.println("Iterative BFS (Brute Force): " + letterCombinationsBruteForce(input));
            System.out.println("Backtracking DFS (Optimal): " + letterCombinationsOptimal(input));
            System.out.println();
        }
    }
}
