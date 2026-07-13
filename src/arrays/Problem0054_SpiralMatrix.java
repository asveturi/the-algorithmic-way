package arrays;

import java.util.*;

/**
 * LeetCode Problem 54: Spiral Matrix
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Keep track of a visited 2D boolean array to record visited cells.
 * Define helper direction arrays for movement: right, down, left, up.
 * Start at position (0, 0) and traverse the matrix, shifting to the next clockwise direction
 * whenever the next step is out of bounds or leads to an already visited cell.
 *
 * Optimal Algorithm:
 * Maintain boundaries: top, bottom, left, and right.
 * 1. Traverse from left to right along the top boundary, then increment top.
 * 2. Traverse from top to bottom along the right boundary, then decrement right.
 * 3. Traverse from right to left along the bottom boundary (if top <= bottom), then decrement bottom.
 * 4. Traverse from bottom to top along the left boundary (if left <= right), then increment left.
 * Repeat this cycle until the boundaries cross each other.
 * This runs in-place without needing a visited matrix.
 */
public class Problem0054_SpiralMatrix {

    // Time Complexity: O(M * N) where M is rows and N is columns.
    // Space Complexity: O(M * N) for the visited boolean array.
    public List<Integer> spiralOrderBruteForce(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) return result;
        
        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean[][] visited = new boolean[rows][cols];
        
        // Directions: Right, Down, Left, Up
        int[] dr = {0, 1, 0, -1};
        int[] dc = {1, 0, -1, 0};
        
        int r = 0, c = 0, di = 0; // Current position and direction index
        for (int i = 0; i < rows * cols; i++) {
            result.add(matrix[r][c]);
            visited[r][c] = true;
            
            int nextR = r + dr[di];
            int nextC = c + dc[di];
            
            // Check if next step is valid and unvisited
            if (nextR >= 0 && nextR < rows && nextC >= 0 && nextC < cols && !visited[nextR][nextC]) {
                r = nextR;
                c = nextC;
            } else {
                // Change direction clockwise
                di = (di + 1) % 4;
                r += dr[di];
                c += dc[di];
            }
        }
        return result;
    }

    // Time Complexity: O(M * N) where M is rows and N is columns.
    // Space Complexity: O(1) auxiliary space (excluding the output list).
    public List<Integer> spiralOrderOptimal(int[][] matrix) {
        List<Integer> result = new ArrayList<>();
        if (matrix == null || matrix.length == 0) return result;
        
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        
        while (left <= right && top <= bottom) {
            // Traverse Right
            for (int col = left; col <= right; col++) {
                result.add(matrix[top][col]);
            }
            top++;
            
            // Traverse Down
            for (int row = top; row <= bottom; row++) {
                result.add(matrix[row][right]);
            }
            right--;
            
            // Traverse Left (ensure we are still within row bounds)
            if (top <= bottom) {
                for (int col = right; col >= left; col--) {
                    result.add(matrix[bottom][col]);
                }
                bottom--;
            }
            
            // Traverse Up (ensure we are still within col bounds)
            if (left <= right) {
                for (int row = bottom; row >= top; row--) {
                    result.add(matrix[row][left]);
                }
                left++;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Problem0054_SpiralMatrix solver = new Problem0054_SpiralMatrix();
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        System.out.println("Input Matrix:");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }

        List<Integer> bruteResult = solver.spiralOrderBruteForce(matrix);
        System.out.println("Spiral Order (Brute Force): " + bruteResult);

        List<Integer> optimalResult = solver.spiralOrderOptimal(matrix);
        System.out.println("Spiral Order (Optimal): " + optimalResult);
    }
}
