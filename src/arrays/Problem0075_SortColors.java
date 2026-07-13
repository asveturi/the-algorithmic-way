package arrays;

import java.util.*;

/**
 * LeetCode Problem 75: Sort Colors
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Use a simple sorting algorithm like Selection Sort to sort the array containing 0s, 1s, and 2s.
 * Loop through the array, find the minimum element in the remaining unsorted portion, and swap it with the current position.
 * This takes O(N^2) time.
 * Alternatively, standard Arrays.sort() can be considered, which takes O(N log N) time.
 *
 * Optimal Algorithm:
 * Use the Dutch National Flag algorithm (one-pass, in-place).
 * Maintain three pointers: low, mid, and high.
 * - Elements before low are 0s.
 * - Elements after high are 2s.
 * - Elements between low and mid (exclusive of mid) are 1s.
 * Iterate mid from 0 to high:
 * - If nums[mid] == 0, swap nums[mid] and nums[low], and increment low and mid.
 * - If nums[mid] == 1, increment mid.
 * - If nums[mid] == 2, swap nums[mid] and nums[high], and decrement high.
 */
public class Problem0075_SortColors {

    // Time Complexity: O(N^2) where N is the length of the array.
    // Space Complexity: O(1) as the sorting is done in-place.
    public void sortColorsBruteForce(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIdx]) {
                    minIdx = j;
                }
            }
            // Swap
            int temp = nums[minIdx];
            nums[minIdx] = nums[i];
            nums[i] = temp;
        }
    }

    // Time Complexity: O(N) where N is the length of the array.
    // Space Complexity: O(1) as the sorting is done in-place in a single pass.
    public void sortColorsOptimal(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;
        
        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        Problem0075_SortColors solver = new Problem0075_SortColors();
        
        int[] nums1 = {2, 0, 2, 1, 1, 0};
        System.out.println("Original: " + Arrays.toString(nums1));
        solver.sortColorsBruteForce(nums1);
        System.out.println("Sorted (Brute Force): " + Arrays.toString(nums1));

        int[] nums2 = {2, 0, 2, 1, 1, 0};
        System.out.println("Original: " + Arrays.toString(nums2));
        solver.sortColorsOptimal(nums2);
        System.out.println("Sorted (Optimal): " + Arrays.toString(nums2));
    }
}
