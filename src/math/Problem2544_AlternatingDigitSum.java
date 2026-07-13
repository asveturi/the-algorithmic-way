package math;

import java.util.*;

/**
 * LeetCode Problem 2544: Alternating Digit Sum
 * Category: Math
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Convert the number to a string to easily access digits from left to right.
 * Initialize a sign variable to 1. Loop through each character of the string,
 * parse it to an integer, multiply by the sign, and add it to the sum.
 * Alternate the sign (+1 to -1 or vice versa) in each iteration.
 *
 * Optimal Algorithm:
 * Extract digits from right to left using modulo 10 and division operations.
 * Maintain a sum and alternate the sign starting with positive (+1) for the rightmost digit.
 * Count the number of digits as we process them.
 * Since the problem requires the most significant digit (leftmost) to be positive,
 * if the total number of digits is even, the rightmost digit must actually be negative.
 * In this case, we simply negate the final sum.
 * This approach avoids string conversion and runs in O(1) auxiliary space.
 */
public class Problem2544_AlternatingDigitSum {

    /**
     * Brute Force approach: Convert to String and traverse from left to right.
     * Time Complexity: O(log10(N)) - to convert the integer to string and traverse it.
     * Space Complexity: O(log10(N)) - to store the string representation.
     */
    public int alternateDigitSumBruteForce(int n) {
        String s = Integer.toString(n);
        int sum = 0;
        int sign = 1;
        for (int i = 0; i < s.length(); i++) {
            sum += (s.charAt(i) - '0') * sign;
            sign = -sign;
        }
        return sum;
    }

    /**
     * Optimal approach: Extract digits right-to-left and adjust sign based on digit count parity.
     * Time Complexity: O(log10(N)) - extracting digits of the number.
     * Space Complexity: O(1) - constant extra space.
     */
    public int alternateDigitSumOptimal(int n) {
        int sum = 0;
        int sign = 1;
        int count = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * sign;
            sign = -sign;
            count++;
            n /= 10;
        }

        // If the number of digits is even, the leftmost digit (which we processed last) would have
        // been assigned a negative sign in our right-to-left processing.
        // Therefore, we reverse the sign of the overall sum to make the leftmost digit positive.
        if (count % 2 == 0) {
            sum = -sum;
        }

        return sum;
    }

    public static void main(String[] args) {
        Problem2544_AlternatingDigitSum solution = new Problem2544_AlternatingDigitSum();
        int[] testCases = {521, 111, 8869};

        System.out.println("Testing Alternating Digit Sum:");
        for (int n : testCases) {
            System.out.printf("Input: %d\n", n);
            System.out.printf("  Brute Force: %d\n", solution.alternateDigitSumBruteForce(n));
            System.out.printf("  Optimal:     %d\n", solution.alternateDigitSumOptimal(n));
        }
    }
}
