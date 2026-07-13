package arrays;

import java.util.*;

/**
 * LeetCode Problem 3101: Count Alternating Subarrays
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Check every possible subarray using two nested loops.
 * For each starting index `i`, extend the subarray to `j`.
 * If nums[j] != nums[j - 1], the subarray remains alternating, so increment the count.
 * If they are equal, the alternating property is broken, so break the inner loop.
 *
 * Optimal Algorithm:
 * Use a dynamic programming or single-pass linear scan approach.
 * Maintain the length of the longest alternating subarray ending at the current index `i` (let's call it `len`).
 * For the first element, `len = 1`.
 * For subsequent elements:
 * - If nums[i] != nums[i - 1], the current element extends the alternating subarray, so `len++`.
 * - If nums[i] == nums[i - 1], the alternating sequence resets, so `len = 1`.
 * At each index `i`, there are exactly `len` alternating subarrays ending at `i`.
 * Add `len` to the running total count.
 * Note: Use `long` for the count to avoid integer overflow as N can be up to 10^5.
 */
public class Problem3101_CountAlternatingSubarrays {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(1) auxiliary space.
    public long countAlternatingSubarraysBruteForce(int[] nums) {
        long count = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            count++; // Single element subarray is always alternating
            for (int j = i + 1; j < n; j++) {
                if (nums[j] != nums[j - 1]) {
                    count++;
                } else {
                    break;
                }
            }
        }

        return count;
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(1) auxiliary space.
    public long countAlternatingSubarraysOptimal(int[] nums) {
        long count = 0;
        int currentLength = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] != nums[i - 1]) {
                currentLength++;
            } else {
                currentLength = 1;
            }
            count += currentLength;
        }

        return count;
    }

    public static void main(String[] args) {
        Problem3101_CountAlternatingSubarrays solver = new Problem3101_CountAlternatingSubarrays();
        int[] nums = {0, 1, 1, 1};

        System.out.println("Array: " + Arrays.toString(nums));

        long bruteResult = solver.countAlternatingSubarraysBruteForce(nums);
        System.out.println("Alternating Subarrays (Brute Force): " + bruteResult);

        long optimalResult = solver.countAlternatingSubarraysOptimal(nums);
        System.out.println("Alternating Subarrays (Optimal):     " + optimalResult);
    }
}
