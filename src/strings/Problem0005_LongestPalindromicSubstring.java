package strings;

/**
 * LeetCode 5: Longest Palindromic Substring
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm:
 * - Generate all possible substrings of the input string.
 * - For each substring, check if it is a palindrome.
 * - Keep track of the longest palindrome found.
 * 
 * Optimal Algorithm (Expand Around Center):
 * - A palindrome is symmetric about its center.
 * - There are 2N - 1 such centers: N single-character centers (odd-length palindromes) 
 *   and N - 1 two-character centers (even-length palindromes).
 * - For each center, expand outwards as long as the left and right characters match.
 * - Keep track of the longest palindromic substring.
 */
public class Problem0005_LongestPalindromicSubstring {

    // Time Complexity: O(N^3) - O(N^2) to generate all substrings, and O(N) to check if a substring is a palindrome.
    // Space Complexity: O(1) - constant extra space.
    public static String longestPalindromeBruteForce(String s) {
        if (s == null || s.length() < 1) return "";
        int n = s.length();
        String longest = "";
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String sub = s.substring(i, j);
                if (isPalindrome(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }
        return longest;
    }

    private static boolean isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Time Complexity: O(N^2) - expanding from 2N - 1 centers takes up to O(N) per center.
    // Space Complexity: O(1) - only using a few pointers.
    public static String longestPalindromeOptimal(String s) {
        if (s == null || s.length() < 1) return "";
        int start = 0, end = 0;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expandAroundCenter(s, i, i); // Odd length palindromes
            int len2 = expandAroundCenter(s, i, i + 1); // Even length palindromes
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private static int expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Length of the palindrome found is right - left - 1
        return right - left - 1;
    }

    public static void main(String[] args) {
        String[] testInputs = {"babad", "cbbd", "a", "ac", "racecar"};
        for (String input : testInputs) {
            System.out.println("Input: \"" + input + "\"");
            System.out.println("Brute Force: \"" + longestPalindromeBruteForce(input) + "\"");
            System.out.println("Optimal: \"" + longestPalindromeOptimal(input) + "\"");
            System.out.println();
        }
    }
}
