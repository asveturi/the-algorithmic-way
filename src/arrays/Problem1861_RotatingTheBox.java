package arrays;

import java.util.*;

/**
 * LeetCode Problem 1861: Rotating the Box
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * 1. Rotate the box 90 degrees clockwise. A cell at original coordinates (r, c) moves to (c, rows - 1 - r) in the new box.
 * 2. Simulate gravity column by column. For each column from top to bottom, if a stone '#' has an empty space '.' below it,
 *    shift it down. Repeat this process until no stones can move down any further (similar to bubble sort mechanism).
 * This takes O(R * C^2) in the worst case.
 *
 * Optimal Algorithm:
 * 1. Apply gravity to the original box row by row (from right to left).
 *    For each row, keep track of the rightmost empty position where a stone can land (initialized to cols - 1).
 *    Iterate from right to left (c = cols - 1 down to 0):
 *    - If box[r][c] is an obstacle '*', the next stone cannot pass it, so update empty = c - 1.
 *    - If box[r][c] is a stone '#', move it to box[r][empty] (if empty != c) and set box[r][c] to '.' if moved,
 *      then update empty = empty - 1.
 *    - If box[r][c] is empty '.', do nothing.
 * 2. After processing all rows, rotate the box 90 degrees clockwise into a new grid of size cols x rows.
 * This takes O(R * C) time.
 */
public class Problem1861_RotatingTheBox {

    // Time Complexity: O(R * C^2) where R is rows and C is columns, due to nested bubble-like shifts.
    // Space Complexity: O(R * C) for storing the rotated grid.
    public char[][] rotateBoxBruteForce(char[][] box) {
        int rows = box.length;
        int cols = box[0].length;
        
        // 1. Rotate 90 degrees clockwise
        char[][] rotated = new char[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                rotated[c][rows - 1 - r] = box[r][c];
            }
        }
        
        // 2. Simulate gravity column by column
        for (int c = 0; c < rows; c++) {
            boolean shifted = true;
            while (shifted) {
                shifted = false;
                for (int r = cols - 2; r >= 0; r--) {
                    if (rotated[r][c] == '#' && rotated[r + 1][c] == '.') {
                        rotated[r + 1][c] = '#';
                        rotated[r][c] = '.';
                        shifted = true;
                    }
                }
            }
        }
        
        return rotated;
    }

    // Time Complexity: O(R * C) where R is rows and C is columns.
    // Space Complexity: O(R * C) for storing the rotated grid.
    public char[][] rotateBoxOptimal(char[][] box) {
        int rows = box.length;
        int cols = box[0].length;
        
        // Apply gravity to each row in-place
        for (int r = 0; r < rows; r++) {
            int empty = cols - 1;
            for (int c = cols - 1; c >= 0; c--) {
                if (box[r][c] == '*') {
                    empty = c - 1;
                } else if (box[r][c] == '#') {
                    if (c != empty) {
                        box[r][empty] = '#';
                        box[r][c] = '.';
                    }
                    empty--;
                }
            }
        }
        
        // Rotate the box 90 degrees clockwise
        char[][] rotated = new char[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                rotated[c][rows - 1 - r] = box[r][c];
            }
        }
        
        return rotated;
    }

    public static void main(String[] args) {
        Problem1861_RotatingTheBox solver = new Problem1861_RotatingTheBox();
        char[][] box1 = {
            {'#', '.', '*', '.'},
            {'#', '#', '*', '.'}
        };

        System.out.println("Original Box:");
        printBox(box1);

        // We clone to preserve input for optimal method
        char[][] box1Copy = cloneBox(box1);

        char[][] bruteResult = solver.rotateBoxBruteForce(box1);
        System.out.println("Rotated Box (Brute Force):");
        printBox(bruteResult);

        char[][] optimalResult = solver.rotateBoxOptimal(box1Copy);
        System.out.println("Rotated Box (Optimal):");
        printBox(optimalResult);
    }

    private static char[][] cloneBox(char[][] box) {
        char[][] copy = new char[box.length][box[0].length];
        for (int i = 0; i < box.length; i++) {
            copy[i] = box[i].clone();
        }
        return copy;
    }

    private static void printBox(char[][] box) {
        for (char[] row : box) {
            System.out.println(Arrays.toString(row));
        }
    }
}
