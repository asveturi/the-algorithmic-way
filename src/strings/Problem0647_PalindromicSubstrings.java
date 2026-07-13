package strings;

/**
 * LeetCode 647: Palindromic Substrings
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm:
 * - Generate all possible substrings of the input string.
 * - For each substring, check if it is a palindrome.
 * - Count the total number of palindromic substrings.
 * 
 * Optimal Algorithm (Expand Around Centers):
 * - A palindrome can be expanded from its center.
 * - There are 2N - 1 possible centers for a string of length N (N single characters, and N - 1 gaps between characters).
 * - For each center, expand outwards as long as the left and right characters match.
 * - Each successful match represents a palindromic substring, incrementing the total count.
 */
public class Problem0647_PalindromicSubstrings {

    // Time Complexity: O(N^3) - generating all substrings takes O(N^2), and checking each takes O(N)
    // Space Complexity: O(1) - constant extra space
    public static int countSubstringsBruteForce(String s) {
        if (s == null || s.length() == 0) return 0;
        int count = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (isPalindrome(s, i, j - 1)) {
                    count++;
                }
            }
        }
        return count;
    }

    private static boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Time Complexity: O(N^2) - 2N-1 centers, and each expansion takes at most O(N)
    // Space Complexity: O(1) - only integer pointers
    public static int countSubstringsOptimal(String s) {
        if (s == null || s.length() == 0) return 0;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expandAroundCenter(s, i, i); // Odd length palindromes
            count += expandAroundCenter(s, i, i + 1); // Even length palindromes
        }
        return count;
    }

    private static int expandAroundCenter(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }

    public static void main(String[] args) {
        String[] testInputs = {"abc", "aaa", "a", "aba"};
        for (String input : testInputs) {
            System.out.println("Input: \"" + input + "\"");
            System.out.println("Brute Force count: " + countSubstringsBruteForce(input));
            System.out.println("Optimal count: " + countSubstringsOptimal(input));
            System.out.println();
        }
    }
}
