package stack_queue;

import java.util.*;

/**
 * LeetCode 1438: Longest Continuous Subarray With Absolute Diff Less Than or Equal to Limit
 * Category: Stack & Queue
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * We check all possible subarrays. For each start index i, we expand to end index j. At each step, we maintain the
 * minimum and maximum values seen in the current subarray. If the difference between the max and min is less than
 * or equal to the limit, we update our maximum length. If it exceeds the limit, we break early for the current start index
 * and move to the next.
 *
 * Optimal Algorithm:
 * Sliding Window with Monotonic Deques. We use a sliding window represented by a left and right pointer.
 * To find the minimum and maximum values in the window in O(1) time, we maintain two double-ended queues (deques):
 * - maxDeque: stores elements in decreasing order (maximum element is always at the front).
 * - minDeque: stores elements in increasing order (minimum element is always at the front).
 * For each element at the right pointer, we add it to both deques. If the difference between the front elements of the
 * two deques exceeds the limit, we shrink the window by moving the left pointer and removing the elements that fall out
 * of the window from our deques. The maximum window size achieved is our result.
 */
public class Problem1438_LongestContinuousSubarrayWithAbsoluteDiff {

    /**
     * Brute Force Approach: Check all subarrays and calculate min/max on the fly.
     * Time Complexity: O(N^2) where N is the length of the array.
     * Space Complexity: O(1) auxiliary space.
     */
    public int longestSubarrayBruteForce(int[] nums, int limit) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int maxLength = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            int minVal = nums[i];
            int maxVal = nums[i];
            for (int j = i; j < n; j++) {
                minVal = Math.min(minVal, nums[j]);
                maxVal = Math.max(maxVal, nums[j]);

                if (maxVal - minVal <= limit) {
                    maxLength = Math.max(maxLength, j - i + 1);
                } else {
                    break; // No need to expand further since the diff will only increase or stay the same
                }
            }
        }

        return maxLength;
    }

    /**
     * Optimal Approach: Sliding Window using Monotonic Deques.
     * Time Complexity: O(N) where N is the length of the array, since each element is pushed and popped at most once.
     * Space Complexity: O(N) for the two deques.
     */
    public int longestSubarrayOptimal(int[] nums, int limit) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Deque<Integer> maxDeque = new LinkedList<>();
        Deque<Integer> minDeque = new LinkedList<>();
        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < nums.length; right++) {
            int val = nums[right];

            // Maintain maxDeque in decreasing order
            while (!maxDeque.isEmpty() && maxDeque.peekLast() < val) {
                maxDeque.pollLast();
            }
            maxDeque.addLast(val);

            // Maintain minDeque in increasing order
            while (!minDeque.isEmpty() && minDeque.peekLast() > val) {
                minDeque.pollLast();
            }
            minDeque.addLast(val);

            // Shrink window if the difference between max and min exceeds the limit
            while (maxDeque.peekFirst() - minDeque.peekFirst() > limit) {
                if (maxDeque.peekFirst() == nums[left]) {
                    maxDeque.pollFirst();
                }
                if (minDeque.peekFirst() == nums[left]) {
                    minDeque.pollFirst();
                }
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        Problem1438_LongestContinuousSubarrayWithAbsoluteDiff solver =
                new Problem1438_LongestContinuousSubarrayWithAbsoluteDiff();

        int[] nums = {8, 2, 4, 7};
        int limit = 4;

        System.out.println("Longest Continuous Subarray with Absolute Diff Test Case:");
        System.out.println("Array: " + Arrays.toString(nums));
        System.out.println("Limit: " + limit);

        int bruteResult = solver.longestSubarrayBruteForce(nums, limit);
        System.out.println("Brute Force Result: " + bruteResult);

        int optimalResult = solver.longestSubarrayOptimal(nums, limit);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
