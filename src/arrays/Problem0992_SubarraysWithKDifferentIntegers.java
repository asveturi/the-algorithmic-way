package arrays;

import java.util.*;

/**
 * LeetCode Problem 992: Subarrays with K Different Integers
 * Category: Arrays
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * Generate all possible subarrays using two nested loops.
 * For each subarray, use a Set to track the distinct elements.
 * If the set size equals k, increment the count. If the set size exceeds k,
 * we can break the inner loop early since adding more elements will only increase or keep the number of distinct elements same.
 *
 * Optimal Algorithm:
 * The number of subarrays with exactly K distinct integers is equivalent to:
 * (Subarrays with at most K distinct integers) - (Subarrays with at most K - 1 distinct integers).
 *
 * We implement a helper function `atMost(nums, K)` using a sliding window:
 * - Maintain a sliding window [left, right] and a frequency map of elements in the window.
 * - Move `right` from 0 to N-1, adding `nums[right]` to the map.
 * - If the size of the map exceeds K, shrink the window by moving `left` to the right and updating frequencies,
 *   until the map size is <= K.
 * - At each step, the number of valid subarrays ending at `right` is `right - left + 1`.
 * - Sum these values up to get the total subarrays with at most K distinct elements.
 */
public class Problem0992_SubarraysWithKDifferentIntegers {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(K) or O(N) to store distinct elements in the Set.
    public int subarraysWithKDistinctBruteForce(int[] nums, int k) {
        int count = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            Set<Integer> distinct = new HashSet<>();
            for (int j = i; j < n; j++) {
                distinct.add(nums[j]);
                if (distinct.size() == k) {
                    count++;
                } else if (distinct.size() > k) {
                    break;
                }
            }
        }
        return count;
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(N) for the frequency map used in sliding window.
    public int subarraysWithKDistinctOptimal(int[] nums, int k) {
        return atMostK(nums, k) - atMostK(nums, k - 1);
    }

    private int atMostK(int[] nums, int k) {
        int left = 0;
        int count = 0;
        Map<Integer, Integer> freqMap = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            freqMap.put(nums[right], freqMap.getOrDefault(nums[right], 0) + 1);

            while (freqMap.size() > k) {
                int leftVal = nums[left];
                freqMap.put(leftVal, freqMap.get(leftVal) - 1);
                if (freqMap.get(leftVal) == 0) {
                    freqMap.remove(leftVal);
                }
                left++;
            }

            count += (right - left + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        Problem0992_SubarraysWithKDifferentIntegers solver = new Problem0992_SubarraysWithKDifferentIntegers();
        int[] nums = {1, 2, 1, 2, 3};
        int k = 2;

        System.out.println("Array: " + Arrays.toString(nums) + ", K: " + k);

        int bruteResult = solver.subarraysWithKDistinctBruteForce(nums, k);
        System.out.println("Subarrays with K Distinct (Brute Force): " + bruteResult);

        int optimalResult = solver.subarraysWithKDistinctOptimal(nums, k);
        System.out.println("Subarrays with K Distinct (Optimal): " + optimalResult);
    }
}
