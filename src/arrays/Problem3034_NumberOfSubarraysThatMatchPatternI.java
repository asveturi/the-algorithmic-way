package arrays;

import java.util.*;

/**
 * LeetCode Problem 3034: Number of Subarrays That Match a Pattern I
 * Category: Arrays
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Check every possible starting index `i` of size `m + 1` subarrays in `nums`.
 * For each starting index, iterate through the pattern of size `m`.
 * Check if the elements at `i + k` and `i + k + 1` satisfy the pattern relation:
 * - If pattern[k] == 1: nums[i + k + 1] must be > nums[i + k]
 * - If pattern[k] == 0: nums[i + k + 1] must be == nums[i + k]
 * - If pattern[k] == -1: nums[i + k + 1] must be < nums[i + k]
 * If all elements in the subarray match the pattern, increment the count.
 *
 * Optimal Algorithm:
 * Transform the original array `nums` of size `N` into a comparison array `diff` of size `N - 1`:
 * - diff[i] = 1 if nums[i + 1] > nums[i]
 * - diff[i] = 0 if nums[i + 1] == nums[i]
 * - diff[i] = -1 if nums[i + 1] < nums[i]
 * The problem is now equivalent to finding the number of occurrences of the array `pattern` (of size `M`)
 * in the array `diff` (of size `N - 1`).
 * We can use the Knuth-Morris-Pratt (KMP) string matching algorithm to find all occurrences in O(N + M) time.
 */
public class Problem3034_NumberOfSubarraysThatMatchPatternI {

    // Time Complexity: O(N * M) where N is the length of nums and M is the length of pattern.
    // Space Complexity: O(1) auxiliary space.
    public int countMatchingSubarraysBruteForce(int[] nums, int[] pattern) {
        int n = nums.length;
        int m = pattern.length;
        int count = 0;

        for (int i = 0; i <= n - m - 1; i++) {
            boolean matches = true;
            for (int k = 0; k < m; k++) {
                if (pattern[k] == 1 && nums[i + k + 1] <= nums[i + k]) {
                    matches = false;
                    break;
                }
                if (pattern[k] == 0 && nums[i + k + 1] != nums[i + k]) {
                    matches = false;
                    break;
                }
                if (pattern[k] == -1 && nums[i + k + 1] >= nums[i + k]) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                count++;
            }
        }
        return count;
    }

    // Time Complexity: O(N + M) where N is the length of nums and M is the length of pattern.
    // Space Complexity: O(N + M) to store the diff array and the LPS array of KMP.
    public int countMatchingSubarraysOptimal(int[] nums, int[] pattern) {
        int n = nums.length;
        int m = pattern.length;
        if (n <= m) return 0;

        // Build the diff array
        int[] diff = new int[n - 1];
        for (int i = 0; i < n - 1; i++) {
            if (nums[i + 1] > nums[i]) {
                diff[i] = 1;
            } else if (nums[i + 1] == nums[i]) {
                diff[i] = 0;
            } else {
                diff[i] = -1;
            }
        }

        // KMP Search of pattern in diff
        return kmpSearch(diff, pattern);
    }

    private int kmpSearch(int[] text, int[] pattern) {
        int n = text.length;
        int m = pattern.length;

        int[] lps = computeLPS(pattern);
        int i = 0; // index for text
        int j = 0; // index for pattern
        int count = 0;

        while (i < n) {
            if (text[i] == pattern[j]) {
                i++;
                j++;
            }

            if (j == m) {
                count++;
                j = lps[j - 1];
            } else if (i < n && text[i] != pattern[j]) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i++;
                }
            }
        }

        return count;
    }

    private int[] computeLPS(int[] pattern) {
        int m = pattern.length;
        int[] lps = new int[m];
        int len = 0;
        int i = 1;

        while (i < m) {
            if (pattern[i] == pattern[len]) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }

    public static void main(String[] args) {
        Problem3034_NumberOfSubarraysThatMatchPatternI solver = new Problem3034_NumberOfSubarraysThatMatchPatternI();
        int[] nums = {1, 2, 3, 4, 3, 2, 5};
        int[] pattern = {1, 1, -1};

        System.out.println("Nums: " + Arrays.toString(nums));
        System.out.println("Pattern: " + Arrays.toString(pattern));

        int bruteResult = solver.countMatchingSubarraysBruteForce(nums, pattern);
        System.out.println("Matching Subarrays (Brute Force): " + bruteResult);

        int optimalResult = solver.countMatchingSubarraysOptimal(nums, pattern);
        System.out.println("Matching Subarrays (Optimal): " + optimalResult);
    }
}
