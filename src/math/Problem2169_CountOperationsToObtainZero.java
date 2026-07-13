package math;

import java.util.*;

/**
 * LeetCode Problem 2169: Count Operations to Obtain Zero
 * Category: Math
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Use a loop that runs while both num1 and num2 are greater than 0. In each step,
 * check if num1 >= num2, and subtract num2 from num1; otherwise subtract num1 from num2.
 * Count each subtraction operation.
 *
 * Optimal Algorithm:
 * Similar to the Euclidean algorithm for finding the GCD, instead of subtracting repeatedly,
 * we can perform division to find how many times one number can be subtracted from the other.
 * If num1 >= num2, the number of operations we can perform is num1 / num2, and the remaining value is num1 % num2.
 * This reduces the time complexity from linear (in terms of values) to logarithmic.
 */
public class Problem2169_CountOperationsToObtainZero {

    /**
     * Brute Force approach: Repeated subtraction.
     * Time Complexity: O(num1 + num2) - in the worst case, e.g., countOperations(10^5, 1).
     * Space Complexity: O(1) - constant space.
     */
    public int countOperationsBruteForce(int num1, int num2) {
        int operations = 0;
        while (num1 > 0 && num2 > 0) {
            if (num1 >= num2) {
                num1 -= num2;
            } else {
                num2 -= num1;
            }
            operations++;
        }
        return operations;
    }

    /**
     * Optimal approach: Division-based subtraction (Euclidean style).
     * Time Complexity: O(log(min(num1, num2))) - logarithmic, similar to Euclidean GCD.
     * Space Complexity: O(1) - constant space.
     */
    public int countOperationsOptimal(int num1, int num2) {
        int operations = 0;
        while (num1 > 0 && num2 > 0) {
            if (num1 >= num2) {
                operations += num1 / num2;
                num1 %= num2;
            } else {
                operations += num2 / num1;
                num2 %= num1;
            }
        }
        return operations;
    }

    public static void main(String[] args) {
        Problem2169_CountOperationsToObtainZero solution = new Problem2169_CountOperationsToObtainZero();
        int num1 = 2, num2 = 3;
        int num3 = 10, num4 = 10;

        System.out.println("Testing Count Operations to Obtain Zero:");
        System.out.printf("Input: num1 = %d, num2 = %d\n", num1, num2);
        System.out.printf("  Brute Force: %d\n", solution.countOperationsBruteForce(num1, num2));
        System.out.printf("  Optimal:     %d\n", solution.countOperationsOptimal(num1, num2));

        System.out.printf("Input: num1 = %d, num2 = %d\n", num3, num4);
        System.out.printf("  Brute Force: %d\n", solution.countOperationsBruteForce(num3, num4));
        System.out.printf("  Optimal:     %d\n", solution.countOperationsOptimal(num3, num4));
    }
}
