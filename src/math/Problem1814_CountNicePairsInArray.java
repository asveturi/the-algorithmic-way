package math;

import java.util.*;

/**
 * LeetCode Problem 1814: Count Nice Pairs in an Array
 * Category: Math
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Check every pair (i, j) where i < j. For each pair, check if nums[i] + rev(nums[j]) == nums[j] + rev(nums[i]).
 * Count all pairs that satisfy this equation.
 *
 * Optimal Algorithm:
 * The equation can be rearranged as:
 *   nums[i] - rev(nums[i]) == nums[j] - rev(nums[j])
 * Let diff(x) = x - rev(x).
 * The condition is met if diff(nums[i]) == diff(nums[j]).
 * We can iterate through the array, calculate diff(nums[i]) for each element, and store the frequency
 * of each difference in a hash map. For each element, the number of nice pairs it can form with previously
 * visited elements is the current count of its difference in the map.
 * Finally, we return the total count modulo 10^9 + 7.
 */
public class Problem1814_CountNicePairsInArray {

    /**
     * Brute Force approach: Compare all pairs.
     * Time Complexity: O(N^2 * log10(M)) - where N is the length of the array, and M is the maximum number in the array.
     * Space Complexity: O(1) - constant space.
     */
    public int countNicePairsBruteForce(int[] nums) {
        int count = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long term1 = (long) nums[i] + reverse(nums[j]);
                long term2 = (long) nums[j] + reverse(nums[i]);
                if (term1 == term2) {
                    count++;
                }
            }
        }
        return count;
    }

    /**
     * Optimal approach: Rearrange the equation and use a Hash Map.
     * Time Complexity: O(N * log10(M)) - where N is the length of the array, and M is the maximum number in the array.
     * Space Complexity: O(N) - to store the frequency of differences in the map.
     */
    public int countNicePairsOptimal(int[] nums) {
        int MOD = 1_000_000_007;
        Map<Integer, Integer> map = new HashMap<>();
        long nicePairs = 0;

        for (int num : nums) {
            int diff = num - reverse(num);
            int count = map.getOrDefault(diff, 0);
            nicePairs = (nicePairs + count) % MOD;
            map.put(diff, count + 1);
        }

        return (int) nicePairs;
    }

    private int reverse(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num /= 10;
        }
        return rev;
    }

    public static void main(String[] args) {
        Problem1814_CountNicePairsInArray solution = new Problem1814_CountNicePairsInArray();
        int[] nums = {42, 11, 1, 97};

        System.out.println("Testing Count Nice Pairs in an Array:");
        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("  Brute Force count: " + solution.countNicePairsBruteForce(nums));
        System.out.println("  Optimal count:     " + solution.countNicePairsOptimal(nums));
    }
}
