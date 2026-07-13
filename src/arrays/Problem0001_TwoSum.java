package arrays;

import java.util.*;

/**
 * LeetCode Problem 1: Two Sum
 * Category: Arrays
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Iterate through every pair of elements in the array using two nested loops.
 * For each pair at indices i and j, check if their sum equals the target.
 * If yes, return the indices [i, j].
 *
 * Optimal Algorithm:
 * Use a HashMap to keep track of the numbers visited so far and their indices.
 * As we iterate through the array, for each number, calculate its complement (target - num).
 * If the complement exists in the map, we have found the two numbers.
 * Return their indices. Otherwise, add the current number and its index to the map.
 */
public class Problem0001_TwoSum {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(1) as no extra space is used.
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(N) for storing elements in the HashMap.
    public int[] twoSumOptimal(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        Problem0001_TwoSum solver = new Problem0001_TwoSum();
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        System.out.println("Input: " + Arrays.toString(nums) + ", Target: " + target);

        int[] bruteForceResult = solver.twoSumBruteForce(nums, target);
        System.out.println("Brute Force Result: " + Arrays.toString(bruteForceResult));

        int[] optimalResult = solver.twoSumOptimal(nums, target);
        System.out.println("Optimal Result: " + Arrays.toString(optimalResult));
    }
}
