package advanced;

import java.util.*;

/**
 * LeetCode Problem 3072: Distribute Elements Into Two Arrays II
 * Category: Advanced
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * Maintain two lists: arr1 and arr2.
 * Initialize arr1 with nums[0], arr2 with nums[1].
 * For each remaining element nums[i]:
 *   Compute greaterCount(arr1, nums[i]) by iterating through arr1 and counting elements > nums[i].
 *   Compute greaterCount(arr2, nums[i]) by iterating through arr2 and counting elements > nums[i].
 *   Compare the counts and distribute nums[i] according to the rules.
 * This takes O(N) per insertion, leading to an overall Time Complexity of O(N^2).
 *
 * Optimal Algorithm:
 * Use coordinate compression and Binary Indexed Trees (Fenwick Trees).
 * 1. Find all unique values in nums, sort them, and map each value to its sorted rank (1-indexed).
 *    This allows us to use Fenwick Trees since the rank of values fits in [1, N].
 * 2. Create two Fenwick Trees: bit1 for arr1 and bit2 for arr2.
 * 3. The function greaterCount(arr, val) is equivalent to: `arr.size() - query(rank(val))`.
 *    where `query(rank(val))` returns the number of elements in the array that are <= val.
 * 4. For each element, query both Fenwick Trees in O(log N) time to get greaterCounts, make the decision,
 *    and update the chosen Fenwick Tree at the element's rank with +1.
 * 5. Concatenate arr1 and arr2 at the end and return.
 * Time Complexity is reduced to O(N log N) and space complexity is O(N).
 */
public class Problem3072_DistributeElementsIntoTwoArraysII {

    // --- Brute Force Approach ---
    public int[] distributeElementsBruteForce(int[] nums) {
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        arr1.add(nums[0]);
        arr2.add(nums[1]);

        for (int i = 2; i < nums.length; i++) {
            int val = nums[i];
            int gc1 = getGreaterCountBruteForce(arr1, val);
            int gc2 = getGreaterCountBruteForce(arr2, val);

            if (gc1 > gc2) {
                arr1.add(val);
            } else if (gc1 < gc2) {
                arr2.add(val);
            } else {
                if (arr1.size() <= arr2.size()) {
                    arr1.add(val);
                } else {
                    arr2.add(val);
                }
            }
        }

        int[] result = new int[nums.length];
        int index = 0;
        for (int num : arr1) result[index++] = num;
        for (int num : arr2) result[index++] = num;
        return result;
    }

    private int getGreaterCountBruteForce(List<Integer> list, int val) {
        int count = 0;
        for (int x : list) {
            if (x > val) {
                count++;
            }
        }
        return count;
    }

    // --- Optimal Approach (Fenwick Tree / BIT) ---
    static class FenwickTree {
        int[] tree;
        int size;

        FenwickTree(int size) {
            this.size = size;
            this.tree = new int[size + 1];
        }

        void update(int i, int delta) {
            while (i <= size) {
                tree[i] += delta;
                i += i & (-i);
            }
        }

        int query(int i) {
            int sum = 0;
            while (i > 0) {
                sum += tree[i];
                i -= i & (-i);
            }
            return sum;
        }
    }

    public int[] distributeElementsOptimal(int[] nums) {
        int n = nums.length;

        // 1. Coordinate Compression
        int[] sortedUnique = nums.clone();
        Arrays.sort(sortedUnique);
        // Find unique elements
        int uniqueCount = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sortedUnique[i] != sortedUnique[i - 1]) {
                sortedUnique[uniqueCount++] = sortedUnique[i];
            }
        }
        sortedUnique = Arrays.copyOf(sortedUnique, uniqueCount);

        // Map value to rank (1-indexed)
        Map<Integer, Integer> rankMap = new HashMap<>();
        for (int i = 0; i < uniqueCount; i++) {
            rankMap.put(sortedUnique[i], i + 1);
        }

        // Initialize lists and Fenwick Trees
        List<Integer> arr1 = new ArrayList<>();
        List<Integer> arr2 = new ArrayList<>();
        FenwickTree bit1 = new FenwickTree(uniqueCount);
        FenwickTree bit2 = new FenwickTree(uniqueCount);

        // First two elements
        arr1.add(nums[0]);
        bit1.update(rankMap.get(nums[0]), 1);

        arr2.add(nums[1]);
        bit2.update(rankMap.get(nums[1]), 1);

        for (int i = 2; i < n; i++) {
            int val = nums[i];
            int rank = rankMap.get(val);

            // greaterCount(arr, val) = total_elements - count_less_or_equal(val)
            int gc1 = arr1.size() - bit1.query(rank);
            int gc2 = arr2.size() - bit2.query(rank);

            if (gc1 > gc2) {
                arr1.add(val);
                bit1.update(rank, 1);
            } else if (gc1 < gc2) {
                arr2.add(val);
                bit2.update(rank, 1);
            } else {
                if (arr1.size() <= arr2.size()) {
                    arr1.add(val);
                    bit1.update(rank, 1);
                } else {
                    arr2.add(val);
                    bit2.update(rank, 1);
                }
            }
        }

        // Combine arrays
        int[] result = new int[n];
        int idx = 0;
        for (int x : arr1) {
            result[idx++] = x;
        }
        for (int x : arr2) {
            result[idx++] = x;
        }
        return result;
    }

    public static void main(String[] args) {
        Problem3072_DistributeElementsIntoTwoArraysII solution = new Problem3072_DistributeElementsIntoTwoArraysII();
        int[] nums = {2, 1, 3, 3};

        System.out.println("Testing Distribute Elements Into Two Arrays II:");
        System.out.println("Input: " + Arrays.toString(nums));
        System.out.println("  Brute Force: " + Arrays.toString(solution.distributeElementsBruteForce(nums)));
        System.out.println("  Optimal:     " + Arrays.toString(solution.distributeElementsOptimal(nums)));
    }
}
