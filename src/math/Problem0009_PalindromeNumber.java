package math;

import java.util.*;

/**
 * LeetCode Problem 9: Palindrome Number
 * Category: Math
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Convert the integer to its string representation. Use two pointers starting from
 * the beginning and the end of the string to check if the characters match as we move
 * towards the middle. Alternatively, reverse the string and check if it equals the original.
 *
 * Optimal Algorithm:
 * Revert half of the integer itself without converting it to a string. Since reversing the entire
 * integer might cause overflow, we only reverse the last half of the digits. If the reverse of the
 * second half is equal to the first half, then the number is a palindrome.
 * For example, for 1221, if we reverse the last two digits to get 12, and the first half is 12, they are equal.
 * We also handle edge cases: negative numbers are not palindromes, and numbers ending in 0 (except 0 itself)
 * are not palindromes.
 */
public class Problem0009_PalindromeNumber {

    /**
     * Brute Force approach: String conversion and comparison.
     * Time Complexity: O(log10(N)) - where N is the input integer, since we iterate through its digits.
     * Space Complexity: O(log10(N)) - to store the string representation of the number.
     */
    public boolean isPalindromeBruteForce(int x) {
        if (x < 0) {
            return false;
        }
        String str = Integer.toString(x);
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    /**
     * Optimal approach: Revert half of the integer digits.
     * Time Complexity: O(log10(N)) - since we divide the number by 10 in every iteration.
     * Space Complexity: O(1) - constant space.
     */
    public boolean isPalindromeOptimal(int x) {
        // Special cases:
        // When x < 0, x is not a palindrome.
        // Also if the last digit of the number is 0, then the first digit of the number also needs to be 0.
        // Only 0 satisfy this property.
        if (x < 0 || (x % 10 == 0 && x != 0)) {
            return false;
        }

        int revertedNumber = 0;
        while (x > revertedNumber) {
            revertedNumber = revertedNumber * 10 + x % 10;
            x /= 10;
        }

        // When the length is an odd number, we can get rid of the middle digit by revertedNumber/10
        // For example when the input is 12321, at the end of the while loop we get x = 12, revertedNumber = 123,
        // since the middle digit doesn't matter in palindrome (it will always equal itself), we can simply get rid of it.
        return x == revertedNumber || x == revertedNumber / 10;
    }

    public static void main(String[] args) {
        Problem0009_PalindromeNumber solution = new Problem0009_PalindromeNumber();
        int[] testCases = {121, -121, 10, 1221, 0, 12321};

        System.out.println("Testing Palindrome Number:");
        for (int x : testCases) {
            System.out.printf("Input: %d\n", x);
            System.out.printf("  Brute Force: %b\n", solution.isPalindromeBruteForce(x));
            System.out.printf("  Optimal:     %b\n", solution.isPalindromeOptimal(x));
        }
    }
}
