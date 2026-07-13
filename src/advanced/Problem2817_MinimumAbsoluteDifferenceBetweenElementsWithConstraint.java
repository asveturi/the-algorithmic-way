package advanced;

import java.util.*;

/**
 * LeetCode Problem 2817: Minimum Absolute Difference Between Elements With Constraint
 * Category: Advanced
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Check all pairs (i, j) such that |i - j| >= x.
 * Calculate the absolute difference |nums[i] - nums[j]| for each pair and track the minimum.
 * This takes O(N^2) time where N is the length of the array, which will time out for N up to 10^5.
 *
 * Optimal Algorithm:
 * Iterate through the array with an index `i` from `x` to `n - 1`.
 * Keep track of the elements that are eligible to be paired with `nums[i]` (i.e. elements at indices `0` to `i - x`).
 * Store these eligible elements in a self-balancing binary search tree, which is a `TreeSet` in Java.
 * For each `i`:
 *   1. Add `nums[i - x]` to the TreeSet.
 *   2. Find the element in the TreeSet closest to `nums[i]`.
 *      This can be done by retrieving the floor (largest element <= nums[i]) and the ceiling (smallest element >= nums[i]).
 *   3. Calculate the absolute differences with these two candidates and update the minimum absolute difference.
 * This runs in O(N log N) time and O(N) auxiliary space.
 */
public class Problem2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint {

    /**
     * Brute Force approach: Compare all pairs with index constraint.
     * Time Complexity: O(N^2) - where N is the length of nums.
     * Space Complexity: O(1)
     */
    public int minAbsoluteDifferenceBruteForce(List<Integer> nums, int x) {
        int n = nums.size();
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + x; j < n; j++) {
                minDiff = Math.min(minDiff, Math.abs(nums.get(i) - nums.get(j)));
            }
        }
        return minDiff;
    }

    /**
     * Optimal approach: Use a TreeSet to query the closest elements.
     * Time Complexity: O(N log N) - where N is the length of nums.
     * Space Complexity: O(N) - to store eligible elements in the TreeSet.
     */
    public int minAbsoluteDifferenceOptimal(List<Integer> nums, int x) {
        int n = nums.size();
        int minDiff = Integer.MAX_VALUE;
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = x; i < n; i++) {
            // Add the element that just became eligible (nums[i - x])
            set.add(nums.get(i - x));

            // Find the closest element in the set to nums[i]
            Integer ceil = set.ceiling(nums.get(i));
            Integer floor = set.floor(nums.get(i));

            if (ceil != null) {
                minDiff = Math.min(minDiff, Math.abs(ceil - nums.get(i)));
            }
            if (floor != null) {
                minDiff = Math.min(minDiff, Math.abs(floor - nums.get(i)));
            }
        }

        return minDiff;
    }

    public static void main(String[] args) {
        Problem2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint solution =
            new Problem2817_MinimumAbsoluteDifferenceBetweenElementsWithConstraint();

        List<Integer> nums = Arrays.asList(4, 3, 2, 4);
        int x = 2;

        System.out.println("Testing Minimum Absolute Difference With Constraint:");
        System.out.println("Input: nums = " + nums + ", x = " + x);
        System.out.println("  Brute Force: " + solution.minAbsoluteDifferenceBruteForce(nums, x));
        System.out.println("  Optimal:     " + solution.minAbsoluteDifferenceOptimal(nums, x));
    }
}
