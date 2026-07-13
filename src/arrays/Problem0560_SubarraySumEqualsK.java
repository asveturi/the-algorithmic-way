package arrays;

import java.util.*;

/**
 * LeetCode Problem 560: Subarray Sum Equals K
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Check every possible subarray using two nested loops.
 * The outer loop selects the starting index of the subarray, and the inner loop extends the subarray
 * to the right, calculating the running sum. If the sum matches `k`, increment the count.
 *
 * Optimal Algorithm:
 * Use a prefix sum prefix-frequency Map.
 * Let the prefix sum at index `i` be `sum`. If there is a subarray ending at `i` with sum `k`,
 * then the prefix sum at the start of this subarray must be `sum - k`.
 * Thus, we maintain a running prefix sum and search for `sum - k` in our frequency map.
 * The value associated with `sum - k` in the map tells us how many prefixes had that sum,
 * and we add that value to our result count.
 * Store the current `sum` in the map, incrementing its count.
 * Initialize the map with (0, 1) to cover the case where the prefix sum itself equals `k`.
 */
public class Problem0560_SubarraySumEqualsK {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(1) auxiliary space.
    public int subarraySumBruteForce(int[] nums, int k) {
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum == k) {
                    count++;
                }
            }
        }
        return count;
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(N) to store the prefix sums in the HashMap.
    public int subarraySumOptimal(int[] nums, int k) {
        int count = 0;
        int sum = 0;
        // Key: prefix sum, Value: frequency of prefix sum
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Base case for subarray starting at index 0

        for (int num : nums) {
            sum += num;
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        Problem0560_SubarraySumEqualsK solver = new Problem0560_SubarraySumEqualsK();
        int[] nums = {1, 1, 1};
        int k = 2;

        System.out.println("Array: " + Arrays.toString(nums) + ", K: " + k);

        int bruteResult = solver.subarraySumBruteForce(nums, k);
        System.out.println("Subarray Sums Equals K (Brute Force): " + bruteResult);

        int optimalResult = solver.subarraySumOptimal(nums, k);
        System.out.println("Subarray Sums Equals K (Optimal): " + optimalResult);
    }
}
