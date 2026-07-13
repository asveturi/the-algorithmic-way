package arrays;

import java.util.*;

/**
 * LeetCode Problem 48: Rotate Image
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Create a helper N x N matrix. Copy each cell from the original matrix to its target rotated position in the helper matrix.
 * Specifically, cell matrix[i][j] goes to helper[j][n - 1 - i].
 * Finally, copy the values from the helper matrix back into the original matrix.
 *
 * Optimal Algorithm:
 * Rotate the matrix in-place.
 * 1. Transpose the matrix: swap cell matrix[i][j] with matrix[j][i] for all i < j.
 * 2. Reverse each row: for each row, swap elements from left and right ends moving towards the center.
 * This effectively rotates the image 90 degrees clockwise.
 */
public class Problem0048_RotateImage {

    // Time Complexity: O(N^2) where N x N is the matrix size.
    // Space Complexity: O(N^2) to store the rotated copy of the matrix.
    public void rotateBruteForce(int[][] matrix) {
        int n = matrix.length;
        int[][] temp = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                temp[j][n - 1 - i] = matrix[i][j];
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = temp[i][j];
            }
        }
    }

    // Time Complexity: O(N^2) where N x N is the matrix size.
    // Space Complexity: O(1) as the rotation is done in-place.
    public void rotateOptimal(int[][] matrix) {
        int n = matrix.length;
        
        // Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        
        // Reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        Problem0048_RotateImage solver = new Problem0048_RotateImage();

        int[][] matrix1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix1);

        solver.rotateBruteForce(matrix1);
        System.out.println("Rotated Matrix (Brute Force):");
        printMatrix(matrix1);

        int[][] matrix2 = {
            {5, 1, 9, 11},
            {2, 4, 8, 10},
            {13, 3, 6, 7},
            {15, 14, 12, 16}
        };

        System.out.println("Original Matrix 2:");
        printMatrix(matrix2);

        solver.rotateOptimal(matrix2);
        System.out.println("Rotated Matrix 2 (Optimal):");
        printMatrix(matrix2);
    }

    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
