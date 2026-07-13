package dynamic_programming;

import java.util.*;

/**
 * LeetCode 546: Remove Boxes
 * Category: Dynamic Programming
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * We model the removal of boxes recursively. In each step, we scan the array to identify all contiguous groups
 * of identical colors. For each group, we simulate removing it, calculate the points gained, construct a new array
 * representing the remaining boxes, and recursively solve the subproblem. We track the maximum points possible.
 * This approach is extremely slow as it explores all permutations of removals, resulting in exponential time complexity.
 *
 * Optimal Algorithm:
 * Interval/Range Dynamic Programming with Memoization.
 * Let dp[i][j][k] represent the maximum points we can get from the subarray boxes[i...j], given that there are k boxes
 * of the same color as boxes[j] adjacent to its right.
 * - Base Case: If i > j, return 0.
 * - Transition:
 *   1. We can remove boxes[j] along with the k boxes of the same color to its right. This yields:
 *      (k + 1) * (k + 1) + solve(i, j - 1, 0)
 *   2. Alternatively, we can search for a box at index m (where i <= m < j) such that boxes[m] == boxes[j].
 *      If we find one, we can first clear the middle portion boxes[m + 1...j - 1] to bring boxes[m] next to the k + 1
 *      boxes of the same color. The score is:
 *      solve(m + 1, j - 1, 0) + solve(i, m, k + 1)
 *   We take the maximum of these options. We also optimize by grouping consecutive boxes of the same color at the start.
 */
public class Problem0546_RemoveBoxes {

    /**
     * Brute Force Approach: Exponential search simulating all combinations of removals.
     * Time Complexity: O(2^N) or worse, where N is the number of boxes.
     * Space Complexity: O(N^2) due to recursion stack and array copies.
     */
    public int removeBoxesBruteForce(int[] boxes) {
        if (boxes == null || boxes.length == 0) return 0;
        return searchBruteForce(boxes);
    }

    private int searchBruteForce(int[] boxes) {
        if (boxes.length == 0) return 0;

        int maxPoints = 0;
        int i = 0;
        while (i < boxes.length) {
            int j = i;
            while (j < boxes.length && boxes[j] == boxes[i]) {
                j++;
            }
            // Continuous group of color boxes[i] has length (j - i)
            int k = j - i;
            int points = k * k;

            // Reconstruct the remaining boxes
            int[] nextBoxes = new int[boxes.length - k];
            int index = 0;
            for (int m = 0; m < boxes.length; m++) {
                if (m < i || m >= j) {
                    nextBoxes[index++] = boxes[m];
                }
            }

            maxPoints = Math.max(maxPoints, points + searchBruteForce(nextBoxes));
            i = j;
        }

        return maxPoints;
    }

    /**
     * Optimal Approach: 3D Dynamic Programming (Interval DP) with memoization.
     * Time Complexity: O(N^4) where N is the number of boxes. There are N^3 states, and we scan the subarray of size N to transition.
     * Space Complexity: O(N^3) for the memoization table.
     */
    public int removeBoxesOptimal(int[] boxes) {
        if (boxes == null || boxes.length == 0) return 0;
        int n = boxes.length;
        int[][][] dp = new int[n][n][n];
        return calculatePoints(boxes, 0, n - 1, 0, dp);
    }

    private int calculatePoints(int[] boxes, int i, int j, int k, int[][][] dp) {
        if (i > j) {
            return 0;
        }

        if (dp[i][j][k] > 0) {
            return dp[i][j][k];
        }

        // Optimization: Collapse identical consecutive boxes at the right end of the interval
        int tempJ = j;
        int tempK = k;
        while (tempJ > i && boxes[tempJ] == boxes[tempJ - 1]) {
            tempJ--;
            tempK++;
        }

        // Option 1: Remove the group at the end directly
        int res = (tempK + 1) * (tempK + 1) + calculatePoints(boxes, i, tempJ - 1, 0, dp);

        // Option 2: Try splitting the subarray at indices m where boxes[m] matches boxes[tempJ]
        for (int m = i; m < tempJ; m++) {
            if (boxes[m] == boxes[tempJ]) {
                res = Math.max(res, calculatePoints(boxes, m + 1, tempJ - 1, 0, dp)
                                  + calculatePoints(boxes, i, m, tempK + 1, dp));
            }
        }

        dp[i][j][k] = res;
        return res;
    }

    public static void main(String[] args) {
        Problem0546_RemoveBoxes solver = new Problem0546_RemoveBoxes();

        // Sample input with a smaller size so the brute force method terminates quickly.
        int[] boxes = {1, 3, 2, 2, 2, 3, 4, 3, 1};

        System.out.println("Remove Boxes Test Case:");
        System.out.println("Boxes: " + Arrays.toString(boxes));

        int bruteResult = solver.removeBoxesBruteForce(boxes);
        System.out.println("Brute Force Result: " + bruteResult);

        int optimalResult = solver.removeBoxesOptimal(boxes);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
