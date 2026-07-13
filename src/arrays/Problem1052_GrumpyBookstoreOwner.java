package arrays;

import java.util.*;

/**
 * LeetCode Problem 1052: Grumpy Bookstore Owner
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Try placing the secret technique window of size `minutes` at every possible start index `i` (from 0 to N - minutes).
 * For each starting position, iterate through the entire customer array to calculate the total satisfied customers:
 * - If the index is within the window `[i, i + minutes - 1]`, the customer is satisfied regardless of grumpy status.
 * - Otherwise, the customer is only satisfied if grumpy[j] == 0.
 * Keep track of the maximum satisfaction achieved.
 *
 * Optimal Algorithm:
 * 1. Calculate the base satisfaction: the sum of customers satisfied when the bookstore owner is not grumpy (grumpy[i] == 0).
 * 2. Use a sliding window of size `minutes` to calculate the maximum additional satisfaction we can gain by applying the technique.
 *    - The additional satisfaction in any window is the sum of customers where grumpy[i] == 1.
 *    - Calculate this value for the first window of size `minutes`.
 *    - Slide the window to the right, adding the new element if grumpy[i] == 1, and subtracting the element leaving the window if grumpy[i-minutes] == 1.
 *    - Track the maximum additional satisfaction.
 * 3. Return base satisfaction + max additional satisfaction.
 */
public class Problem1052_GrumpyBookstoreOwner {

    // Time Complexity: O(N * minutes) or O(N^2) in the worst case where N is the number of elements.
    // Space Complexity: O(1) auxiliary space.
    public int maxSatisfiedBruteForce(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int maxSatisfied = 0;

        for (int i = 0; i <= n - minutes; i++) {
            int currentSatisfied = 0;
            for (int j = 0; j < n; j++) {
                if (j >= i && j < i + minutes) {
                    currentSatisfied += customers[j];
                } else if (grumpy[j] == 0) {
                    currentSatisfied += customers[j];
                }
            }
            maxSatisfied = Math.max(maxSatisfied, currentSatisfied);
        }

        return maxSatisfied;
    }

    // Time Complexity: O(N) where N is the number of elements. We make two single passes over the array.
    // Space Complexity: O(1) auxiliary space.
    public int maxSatisfiedOptimal(int[] customers, int[] grumpy, int minutes) {
        int n = customers.length;
        int baseSatisfaction = 0;

        // Step 1: Calculate baseline satisfaction when owner is not grumpy
        for (int i = 0; i < n; i++) {
            if (grumpy[i] == 0) {
                baseSatisfaction += customers[i];
            }
        }

        // Step 2: Use sliding window to find max additional satisfaction
        int additionalSatisfaction = 0;
        for (int i = 0; i < minutes; i++) {
            if (grumpy[i] == 1) {
                additionalSatisfaction += customers[i];
            }
        }

        int maxAdditional = additionalSatisfaction;
        for (int i = minutes; i < n; i++) {
            // Add new element entering the window
            if (grumpy[i] == 1) {
                additionalSatisfaction += customers[i];
            }
            // Remove element leaving the window
            if (grumpy[i - minutes] == 1) {
                additionalSatisfaction -= customers[i - minutes];
            }
            maxAdditional = Math.max(maxAdditional, additionalSatisfaction);
        }

        return baseSatisfaction + maxAdditional;
    }

    public static void main(String[] args) {
        Problem1052_GrumpyBookstoreOwner solver = new Problem1052_GrumpyBookstoreOwner();
        int[] customers = {1, 0, 1, 2, 1, 1, 7, 5};
        int[] grumpy = {0, 1, 0, 1, 0, 1, 0, 1};
        int minutes = 3;

        System.out.println("Customers: " + Arrays.toString(customers));
        System.out.println("Grumpy: " + Arrays.toString(grumpy));
        System.out.println("Minutes: " + minutes);

        int bruteResult = solver.maxSatisfiedBruteForce(customers, grumpy, minutes);
        System.out.println("Max Satisfied Customers (Brute Force): " + bruteResult);

        int optimalResult = solver.maxSatisfiedOptimal(customers, grumpy, minutes);
        System.out.println("Max Satisfied Customers (Optimal): " + optimalResult);
    }
}
