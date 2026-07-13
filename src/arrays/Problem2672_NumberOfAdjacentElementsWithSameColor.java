package arrays;

import java.util.*;

/**
 * LeetCode Problem 2672: Number of Adjacent Elements With the Same Color
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * For each query, update the color of the element at the specified index.
 * Then, iterate through the entire array from index 0 to N-2, counting how many adjacent pairs
 * have the same non-zero color. Store this count in the result array for each query.
 *
 * Optimal Algorithm:
 * Maintain a running count of adjacent pairs with the same non-zero color.
 * For each query at `index` with `color`:
 * - If `nums[index]` was already colored, check if it was matching its neighbors `index-1` and `index+1`.
 *   If so, decrement our running count.
 * - Update the color of `nums[index] = color`.
 * - Check if the new color matches its neighbors `index-1` and `index+1` (and they are non-zero).
 *   If so, increment our running count.
 * This updates the count in O(1) time per query.
 */
public class Problem2672_NumberOfAdjacentElementsWithSameColor {

    // Time Complexity: O(Q * N) where Q is the number of queries and N is the array length.
    // Space Complexity: O(N) to maintain the array representation.
    public int[] colorArrayBruteForce(int n, int[][] queries) {
        int[] nums = new int[n];
        int[] answer = new int[queries.length];

        for (int i = 0; i < queries.length; i++) {
            int index = queries[i][0];
            int color = queries[i][1];
            nums[index] = color;

            int count = 0;
            for (int j = 0; j < n - 1; j++) {
                if (nums[j] != 0 && nums[j] == nums[j + 1]) {
                    count++;
                }
            }
            answer[i] = count;
        }

        return answer;
    }

    // Time Complexity: O(Q) where Q is the number of queries.
    // Space Complexity: O(N) to maintain the array representation.
    public int[] colorArrayOptimal(int n, int[][] queries) {
        int[] nums = new int[n];
        int[] answer = new int[queries.length];
        int currentCount = 0;

        for (int i = 0; i < queries.length; i++) {
            int idx = queries[i][0];
            int color = queries[i][1];

            // 1. Subtract contribution of existing color before changing
            if (nums[idx] != 0) {
                if (idx > 0 && nums[idx] == nums[idx - 1]) {
                    currentCount--;
                }
                if (idx < n - 1 && nums[idx] == nums[idx + 1]) {
                    currentCount--;
                }
            }

            // 2. Apply new color
            nums[idx] = color;

            // 3. Add contribution of new color
            if (idx > 0 && nums[idx] == nums[idx - 1] && nums[idx - 1] != 0) {
                currentCount++;
            }
            if (idx < n - 1 && nums[idx] == nums[idx + 1] && nums[idx + 1] != 0) {
                currentCount++;
            }

            answer[i] = currentCount;
        }

        return answer;
    }

    public static void main(String[] args) {
        Problem2672_NumberOfAdjacentElementsWithSameColor solver = new Problem2672_NumberOfAdjacentElementsWithSameColor();
        int n = 4;
        int[][] queries = {
            {0, 2}, {1, 2}, {3, 1}, {1, 1}, {2, 1}
        };

        System.out.println("Array Length: " + n + ", Queries: " + Arrays.deepToString(queries));

        int[] bruteResult = solver.colorArrayBruteForce(n, queries);
        System.out.println("Brute Force Result: " + Arrays.toString(bruteResult));

        int[] optimalResult = solver.colorArrayOptimal(n, queries);
        System.out.println("Optimal Result:     " + Arrays.toString(optimalResult));
    }
}
