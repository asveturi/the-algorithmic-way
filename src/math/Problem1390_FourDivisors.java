package math;

import java.util.*;

/**
 * LeetCode Problem 1390: Four Divisors
 * Category: Math
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * For each number in the array, find all of its divisors by iterating from 1 to the number itself.
 * If the total number of divisors is exactly 4, sum them and add to the global sum.
 *
 * Optimal Algorithm:
 * For each number, we only need to search for divisors up to the square root of the number.
 * If a number `d` divides `n` evenly, then both `d` and `n / d` are divisors.
 * We can collect these divisors. If the count of divisors exceeds 4 at any point, we stop processing that number.
 * If the final count of divisors for a number is exactly 4, we add the sum of those 4 divisors to the answer.
 */
public class Problem1390_FourDivisors {

    /**
     * Brute Force approach: Finding divisors by iterating up to the number.
     * Time Complexity: O(N * M) - where N is the length of the array, and M is the maximum value in the array.
     * Space Complexity: O(1) - constant extra space.
     */
    public int sumFourDivisorsBruteForce(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            int divisorCount = 0;
            int divisorSum = 0;
            for (int i = 1; i <= num; i++) {
                if (num % i == 0) {
                    divisorCount++;
                    divisorSum += i;
                }
            }
            if (divisorCount == 4) {
                totalSum += divisorSum;
            }
        }
        return totalSum;
    }

    /**
     * Optimal approach: Iterating up to sqrt(num).
     * Time Complexity: O(N * sqrt(M)) - where N is the length of the array, and M is the maximum value in the array.
     * Space Complexity: O(1) - constant extra space.
     */
    public int sumFourDivisorsOptimal(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            int divisorCount = 0;
            int divisorSum = 0;
            for (int i = 1; i * i <= num; i++) {
                if (num % i == 0) {
                    if (i * i == num) {
                        divisorCount++;
                        divisorSum += i;
                    } else {
                        divisorCount += 2;
                        divisorSum += i + (num / i);
                    }
                    if (divisorCount > 4) {
                        break;
                    }
                }
            }
            if (divisorCount == 4) {
                totalSum += divisorSum;
            }
        }
        return totalSum;
    }

    public static void main(String[] args) {
        Problem1390_FourDivisors solution = new Problem1390_FourDivisors();
        int[] nums = {21, 4, 7, 16};

        System.out.println("Testing Four Divisors:");
        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("  Brute Force Sum: " + solution.sumFourDivisorsBruteForce(nums));
        System.out.println("  Optimal Sum:     " + solution.sumFourDivisorsOptimal(nums));
    }
}
