package design;

import java.util.*;

/**
 * LeetCode Problem 723: Candy Crush
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Simulation of the Candy Crush game.
 * 1. Find all horizontal and vertical triplets (or longer lines) of same candy values (non-zero).
 *    To mark them, copy the board to a temp board or store the coordinates in a Set.
 * 2. If no candies are marked for crushing, terminate.
 * 3. Otherwise, for the crush phase, convert the marked candies to 0.
 * 4. For the gravity phase, create a temporary list for each column, collect all non-zero
 *    elements, pad with leading zeros, and copy them back into the column.
 * 5. Recursively or iteratively call the simulation until stable.
 * This approach allocates multiple lists and sets in every loop iteration.
 *
 * Optimal Algorithm:
 * Optimizes the simulation by doing in-place matching and in-place gravity using two pointers.
 * 1. Scanning and marking in-place: We scan the board. If we find three consecutive elements
 *    with the same value (horizontal or vertical), we mark them by making their value negative.
 *    Using `Math.abs(board[r][c])` allows us to check for matches without being affected by
 *    previously marked elements in the current pass.
 * 2. In-place gravity: For each column, we read from bottom to top. We write non-zero (positive)
 *    elements from bottom to top using a write pointer. Once all positive elements are placed,
 *    we fill the remaining top spaces of the column with 0.
 * This avoids memory allocation during the gravity phase and runs in O(1) auxiliary space (excluding recursion stack).
 */
public class Problem0723_CandyCrush {

    /**
     * Brute Force approach: Simulation with helper lists and collections for gravity.
     * Time Complexity: O((R * C)^2) - since each simulation step takes O(R * C) and can run up to O(R * C) times.
     * Space Complexity: O(R * C) - due to extra lists/sets created during matching and gravity.
     */
    public int[][] candyCrushBruteForce(int[][] board) {
        int R = board.length;
        int C = board[0].length;
        boolean[][] toCrush = new boolean[R][C];
        boolean crushNeeded = false;

        // Check horizontal
        for (int r = 0; r < R; r++) {
            for (int c = 0; c + 2 < C; c++) {
                int val = Math.abs(board[r][c]);
                if (val != 0 && Math.abs(board[r][c + 1]) == val && Math.abs(board[r][c + 2]) == val) {
                    toCrush[r][c] = true;
                    toCrush[r][c + 1] = true;
                    toCrush[r][c + 2] = true;
                    crushNeeded = true;
                }
            }
        }

        // Check vertical
        for (int r = 0; r + 2 < R; r++) {
            for (int c = 0; c < C; c++) {
                int val = Math.abs(board[r][c]);
                if (val != 0 && Math.abs(board[r + 1][c]) == val && Math.abs(board[r + 2][c]) == val) {
                    toCrush[r][c] = true;
                    toCrush[r + 1][c] = true;
                    toCrush[r + 2][c] = true;
                    crushNeeded = true;
                }
            }
        }

        if (!crushNeeded) {
            return board;
        }

        // Crush phase
        for (int r = 0; r < R; r++) {
            for (int c = 0; c < C; c++) {
                if (toCrush[r][c]) {
                    board[r][c] = 0;
                }
            }
        }

        // Gravity phase (allocating helper lists)
        for (int c = 0; c < C; c++) {
            List<Integer> columnCandies = new ArrayList<>();
            for (int r = R - 1; r >= 0; r--) {
                if (board[r][c] != 0) {
                    columnCandies.add(board[r][c]);
                }
            }
            int index = 0;
            for (int r = R - 1; r >= 0; r--) {
                if (index < columnCandies.size()) {
                    board[r][c] = columnCandies.get(index++);
                } else {
                    board[r][c] = 0;
                }
            }
        }

        return candyCrushBruteForce(board);
    }

    /**
     * Optimal approach: In-place matching and in-place gravity using two pointers.
     * Time Complexity: O((R * C)^2) - worst-case time complexity, but much faster in practice due to zero memory allocations.
     * Space Complexity: O(1) - auxiliary space (ignoring recursion stack).
     */
    public int[][] candyCrushOptimal(int[][] board) {
        int R = board.length;
        int C = board[0].length;
        boolean crushNeeded = false;

        // 1. Check horizontal matches
        for (int r = 0; r < R; r++) {
            for (int c = 0; c + 2 < C; c++) {
                int val = Math.abs(board[r][c]);
                if (val != 0 && Math.abs(board[r][c + 1]) == val && Math.abs(board[r][c + 2]) == val) {
                    board[r][c] = -val;
                    board[r][c + 1] = -val;
                    board[r][c + 2] = -val;
                    crushNeeded = true;
                }
            }
        }

        // 2. Check vertical matches (mark as negative)
        for (int r = 0; r + 2 < R; r++) {
            for (int c = 0; c < C; c++) {
                int val = Math.abs(board[r][c]);
                if (val != 0 && Math.abs(board[r + 1][c]) == val && Math.abs(board[r + 2][c]) == val) {
                    board[r][c] = -val;
                    board[r + 1][c] = -val;
                    board[r + 2][c] = -val;
                    crushNeeded = true;
                }
            }
        }

        // 3. Gravity phase: process each column in-place
        if (crushNeeded) {
            for (int c = 0; c < C; c++) {
                int writeRow = R - 1;
                for (int r = R - 1; r >= 0; r--) {
                    if (board[r][c] > 0) {
                        board[writeRow][c] = board[r][c];
                        writeRow--;
                    }
                }
                while (writeRow >= 0) {
                    board[writeRow][c] = 0;
                    writeRow--;
                }
            }
            return candyCrushOptimal(board);
        }

        return board;
    }

    public static void main(String[] args) {
        Problem0723_CandyCrush solution = new Problem0723_CandyCrush();
        int[][] boardBF = {
            {110, 5, 112, 113, 114},
            {210, 211, 5, 213, 214},
            {310, 311, 3, 313, 314},
            {411, 412, 5, 414, 415},
            {111, 111, 111, 114, 115},
            {511, 512, 513, 114, 115},
            {611, 612, 613, 114, 115},
            {711, 712, 713, 714, 715},
            {811, 812, 813, 814, 815},
            {911, 912, 913, 914, 915}
        };

        // Deep copy for optimal board
        int[][] boardOpt = new int[boardBF.length][boardBF[0].length];
        for (int i = 0; i < boardBF.length; i++) {
            boardOpt[i] = boardBF[i].clone();
        }

        System.out.println("Testing Candy Crush:");
        int[][] resultBF = solution.candyCrushBruteForce(boardBF);
        int[][] resultOpt = solution.candyCrushOptimal(boardOpt);

        System.out.println("Brute Force Result Board matches Optimal? " + Arrays.deepEquals(resultBF, resultOpt));
        System.out.println("Result Board:");
        for (int[] row : resultOpt) {
            System.out.println(Arrays.toString(row));
        }
    }
}
