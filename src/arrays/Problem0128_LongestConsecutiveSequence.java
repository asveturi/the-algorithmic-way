package arrays;

import java.util.*;

/**
 * LeetCode Problem 128: Longest Consecutive Sequence
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * For each number `num` in the array, check if it can be the start of a consecutive sequence.
 * We do this by searching for `num + 1`, `num + 2`, etc., in the array using a linear search helper method.
 * Keep track of the maximum sequence length found.
 *
 * Optimal Algorithm:
 * Insert all numbers into a HashSet to allow O(1) lookup.
 * Iterate through the array elements. For each element `num`, check if it is the starting element of a sequence
 * by verifying if `num - 1` exists in the set.
 * If `num - 1` does not exist, then `num` is a starting point.
 * From `num`, count the consecutive elements (`num + 1`, `num + 2`, ...) that exist in the set.
 * Update the maximum sequence length accordingly.
 */
public class Problem0128_LongestConsecutiveSequence {

    // Time Complexity: O(N^3) in the worst case (or O(N^2) if searching is optimized, but here we do simple linear searches).
    // Space Complexity: O(1) auxiliary space.
    public int longestConsecutiveBruteForce(int[] nums) {
        int longestStreak = 0;

        for (int num : nums) {
            int currentNum = num;
            int currentStreak = 1;

            while (arrayContains(nums, currentNum + 1)) {
                currentNum += 1;
                currentStreak += 1;
            }

            longestStreak = Math.max(longestStreak, currentStreak);
        }

        return longestStreak;
    }

    private boolean arrayContains(int[] nums, int target) {
        for (int num : nums) {
            if (num == target) {
                return true;
            }
        }
        return false;
    }

    // Time Complexity: O(N) since each element is touched at most a constant number of times.
    // Space Complexity: O(N) to store the elements in the HashSet.
    public int longestConsecutiveOptimal(int[] nums) {
        Set<Integer> numSet = new HashSet<>();
        for (int num : nums) {
            numSet.add(num);
        }

        int longestStreak = 0;

        for (int num : numSet) {
            // Check if it is the start of a sequence
            if (!numSet.contains(num - 1)) {
                int currentNum = num;
                int currentStreak = 1;

                while (numSet.contains(currentNum + 1)) {
                    currentNum += 1;
                    currentStreak += 1;
                }

                longestStreak = Math.max(longestStreak, currentStreak);
            }
        }

        return longestStreak;
    }

    public static void main(String[] args) {
        Problem0128_LongestConsecutiveSequence solver = new Problem0128_LongestConsecutiveSequence();
        int[] nums = {100, 4, 200, 1, 3, 2};

        System.out.println("Input Array: " + Arrays.toString(nums));

        int bruteResult = solver.longestConsecutiveBruteForce(nums);
        System.out.println("Longest Consecutive Sequence (Brute Force): " + bruteResult);

        int optimalResult = solver.longestConsecutiveOptimal(nums);
        System.out.println("Longest Consecutive Sequence (Optimal): " + optimalResult);
    }
}
