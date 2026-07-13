package design;

import java.util.*;

/**
 * LeetCode Problem 3071: Minimum Operations to Write the Letter Y on a Grid
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * For each of the 6 possible choices of values for Y cells (i) and non-Y cells (j) such that i != j (where i, j in {0, 1, 2}):
 * Scan the entire grid. For each cell, check if it belongs to Y. If it does and its value is not i, count it as an operation.
 * If it does not belong to Y and its value is not j, count it as an operation.
 * Sum these operations for the entire grid. Keep track of the minimum operations across all 6 choices.
 * This scans the entire grid 6 times.
 *
 * Optimal Algorithm:
 * Perform a single pass over the grid.
 * Identify whether each cell (r, c) belongs to Y:
 *   - Main diagonal up to center: r == c and r <= n/2
 *   - Anti-diagonal up to center: r + c == n - 1 and r <= n/2
 *   - Vertical line from center to bottom: c == n/2 and r >= n/2
 * Increment the frequency of the cell value in either the Y frequency map/array or the non-Y frequency map/array.
 * Also track the total number of cells in Y (totalY) and not in Y (totalNonY).
 * After counting, check the 6 combinations of i (value for Y) and j (value for non-Y) where i != j:
 *   Cost = (totalY - yCount[i]) + (totalNonY - nonYCount[j])
 * Return the minimum cost. This only scans the grid once.
 */
public class Problem3071_MinimumOperationsToWriteYOnGrid {

    private boolean isYCell(int r, int c, int n) {
        int mid = n / 2;
        if (r == c && r <= mid) {
            return true;
        }
        if (r + c == n - 1 && r <= mid) {
            return true;
        }
        if (c == mid && r >= mid) {
            return true;
        }
        return false;
    }

    /**
     * Brute Force approach: Re-scans grid for all 6 possible configurations.
     * Time Complexity: O(6 * N^2) = O(N^2)
     * Space Complexity: O(1)
     */
    public int minimumOperationsToWriteYBruteForce(int[][] grid) {
        int n = grid.length;
        int minOps = Integer.MAX_VALUE;

        // Try all combinations of i (Y value) and j (non-Y value) with i != j
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                if (i == j) continue;

                int currentOps = 0;
                for (int r = 0; r < n; r++) {
                    for (int c = 0; c < n; c++) {
                        boolean isY = isYCell(r, c, n);
                        if (isY) {
                            if (grid[r][c] != i) {
                                currentOps++;
                            }
                        } else {
                            if (grid[r][c] != j) {
                                currentOps++;
                            }
                        }
                    }
                }
                minOps = Math.min(minOps, currentOps);
            }
        }
        return minOps;
    }

    /**
     * Optimal approach: Single pass grid scan, then O(1) check of combinations.
     * Time Complexity: O(N^2) - single pass.
     * Space Complexity: O(1)
     */
    public int minimumOperationsToWriteYOptimal(int[][] grid) {
        int n = grid.length;
        int[] yCount = new int[3];
        int[] nonYCount = new int[3];
        int totalY = 0;
        int totalNonY = 0;

        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++) {
                int val = grid[r][c];
                if (isYCell(r, c, n)) {
                    yCount[val]++;
                    totalY++;
                } else {
                    nonYCount[val]++;
                    totalNonY++;
                }
            }
        }

        int minOps = Integer.MAX_VALUE;
        for (int i = 0; i <= 2; i++) {
            for (int j = 0; j <= 2; j++) {
                if (i == j) continue;
                int currentOps = (totalY - yCount[i]) + (totalNonY - nonYCount[j]);
                minOps = Math.min(minOps, currentOps);
            }
        }

        return minOps;
    }

    public static void main(String[] args) {
        Problem3071_MinimumOperationsToWriteYOnGrid solution = new Problem3071_MinimumOperationsToWriteYOnGrid();
        int[][] grid = {
            {1, 2, 2},
            {1, 1, 0},
            {0, 1, 0}
        };

        System.out.println("Testing Minimum Operations to Write Y:");
        System.out.println("Brute Force Ops: " + solution.minimumOperationsToWriteYBruteForce(grid));
        System.out.println("Optimal Ops:     " + solution.minimumOperationsToWriteYOptimal(grid));
    }
}
