package design;

import java.util.*;

/**
 * LeetCode Problem 1865: Finding Pairs With a Certain Sum
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * - add(index, val): Directly update nums2[index] += val.
 * - count(tot): Loop through each element of nums1 and each element of nums2.
 *   Count how many pairs (i, j) satisfy nums1[i] + nums2[j] == tot.
 *   This count operation is O(N1 * N2) where N1 and N2 are sizes of nums1 and nums2 respectively.
 *
 * Optimal Algorithm:
 * Store frequencies of values in nums2 in a Hash Map.
 * - add(index, val):
 *   1. Retrieve the old value oldVal = nums2[index].
 *   2. Update nums2[index] = oldVal + val.
 *   3. Update the frequency map by decrementing the count of oldVal and incrementing the count of oldVal + val.
 *   This runs in O(1) time.
 * - count(tot):
 *   Iterate through all elements x in nums1. For each x, the required value from nums2 is tot - x.
 *   Look up tot - x in the frequency map and add its frequency to the total pair count.
 *   This runs in O(N1) time, which is highly efficient since N1 is typically small (<= 1000).
 */
public class Problem1865_FindingPairsWithCertainSum {

    // --- Brute Force System ---
    public static class FindSumPairsBruteForce {
        private final int[] nums1;
        private final int[] nums2;

        public FindSumPairsBruteForce(int[] nums1, int[] nums2) {
            this.nums1 = nums1.clone();
            this.nums2 = nums2.clone();
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public void add(int index, int val) {
            nums2[index] += val;
        }

        /**
         * Time Complexity: O(N1 * N2) - where N1 = nums1.length, N2 = nums2.length.
         * Space Complexity: O(1)
         */
        public int count(int tot) {
            int count = 0;
            for (int x : nums1) {
                for (int y : nums2) {
                    if (x + y == tot) {
                        count++;
                    }
                }
            }
            return count;
        }
    }

    // --- Optimal System ---
    public static class FindSumPairsOptimal {
        private final int[] nums1;
        private final int[] nums2;
        private final Map<Integer, Integer> nums2Freq;

        public FindSumPairsOptimal(int[] nums1, int[] nums2) {
            this.nums1 = nums1.clone();
            this.nums2 = nums2.clone();
            this.nums2Freq = new HashMap<>();
            for (int x : nums2) {
                nums2Freq.put(x, nums2Freq.getOrDefault(x, 0) + 1);
            }
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public void add(int index, int val) {
            int oldVal = nums2[index];
            int newVal = oldVal + val;
            nums2[index] = newVal;

            // Update Map
            nums2Freq.put(oldVal, nums2Freq.get(oldVal) - 1);
            if (nums2Freq.get(oldVal) == 0) {
                nums2Freq.remove(oldVal);
            }
            nums2Freq.put(newVal, nums2Freq.getOrDefault(newVal, 0) + 1);
        }

        /**
         * Time Complexity: O(N1) - where N1 = nums1.length.
         * Space Complexity: O(1)
         */
        public int count(int tot) {
            int pairCount = 0;
            for (int x : nums1) {
                int target = tot - x;
                pairCount += nums2Freq.getOrDefault(target, 0);
            }
            return pairCount;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 1, 2, 2, 2, 3};
        int[] nums2 = {1, 4, 5, 2, 5, 4};

        System.out.println("Testing Finding Pairs With a Certain Sum (Brute Force vs Optimal):");

        FindSumPairsBruteForce pairsBF = new FindSumPairsBruteForce(nums1, nums2);
        FindSumPairsOptimal pairsOpt = new FindSumPairsOptimal(nums1, nums2);

        System.out.println("BF Count 7: " + pairsBF.count(7));   // 8
        System.out.println("Opt Count 7: " + pairsOpt.count(7)); // 8

        pairsBF.add(3, 2); // nums2[3] was 2, now 4
        pairsOpt.add(3, 2);

        System.out.println("BF Count 7 after add: " + pairsBF.count(7));   // 11
        System.out.println("Opt Count 7 after add: " + pairsOpt.count(7)); // 11

        pairsBF.add(1, 3); // nums2[1] was 4, now 7
        pairsOpt.add(1, 3);

        System.out.println("BF Count 8: " + pairsBF.count(8));   // 11
        System.out.println("Opt Count 8: " + pairsOpt.count(8)); // 11
    }
}
