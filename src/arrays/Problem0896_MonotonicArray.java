package arrays;

import java.util.*;

/**
 * LeetCode Problem 896: Monotonic Array
 * Category: Arrays
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Check if the array is monotonic increasing by comparing every pair of elements (i, j) where i < j.
 * If for any pair, nums[i] > nums[j], then it is not monotonic increasing.
 * Similarly, check if the array is monotonic decreasing by verifying if for any pair (i, j) where i < j,
 * nums[i] < nums[j]. If either of the checks (increasing or decreasing) passes, return true.
 * This takes O(N^2) time.
 *
 * Optimal Algorithm:
 * Traverse the array once from index 0 to N-2.
 * Keep two boolean flags: `increasing` and `decreasing` initialized to true.
 * For each pair of adjacent elements:
 * - If nums[i] > nums[i+1], it cannot be increasing, so set `increasing` to false.
 * - If nums[i] < nums[i+1], it cannot be decreasing, so set `decreasing` to false.
 * If at the end of the array, either flag remains true, then the array is monotonic.
 */
public class Problem0896_MonotonicArray {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(1) as no extra space is used.
    public boolean isMonotonicBruteForce(int[] nums) {
        boolean isInc = true;
        boolean isDec = true;
        int n = nums.length;

        // Check monotonic increasing
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] > nums[j]) {
                    isInc = false;
                    break;
                }
            }
            if (!isInc) break;
        }

        // Check monotonic decreasing
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] < nums[j]) {
                    isDec = false;
                    break;
                }
            }
            if (!isDec) break;
        }

        return isInc || isDec;
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(1) as no extra space is used.
    public boolean isMonotonicOptimal(int[] nums) {
        boolean increasing = true;
        boolean decreasing = true;

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] > nums[i + 1]) {
                increasing = false;
            }
            if (nums[i] < nums[i + 1]) {
                decreasing = false;
            }
        }

        return increasing || decreasing;
    }

    public static void main(String[] args) {
        Problem0896_MonotonicArray solver = new Problem0896_MonotonicArray();
        int[] nums = {1, 2, 2, 3};

        System.out.println("Array: " + Arrays.toString(nums));

        boolean bruteResult = solver.isMonotonicBruteForce(nums);
        System.out.println("Is Monotonic (Brute Force): " + bruteResult);

        boolean optimalResult = solver.isMonotonicOptimal(nums);
        System.out.println("Is Monotonic (Optimal): " + optimalResult);
    }
}
