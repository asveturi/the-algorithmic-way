package graphs;

import java.util.*;

/**
 * LeetCode 200: Number of Islands
 * Category: Graphs
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * We iterate through the grid. When we find a land cell ('1'), we perform a Breadth-First Search (BFS) or Depth-First
 * Search (DFS) to find all connected land cells. We track visited coordinates using an explicit Set of Strings
 * (e.g., "row,col") to prevent modifying the original grid. This is slower due to coordinate string serialization
 * and HashSet lookups.
 *
 * Optimal Algorithm:
 * DFS with in-place modification. When we encounter a land cell ('1'), we increment our island count and run a recursive
 * DFS. During the DFS, we sink the island by changing visited land cells ('1') to water ('0'). This eliminates the need
 * for any auxiliary space like a visited set, using only the call stack space.
 */
public class Problem0200_NumberOfIslands {

    /**
     * Brute Force Approach: DFS using a visited Set of Strings.
     * Time Complexity: O(M * N) where M is the number of rows and N is the number of columns.
     * Space Complexity: O(M * N) to store coordinates in the visited Set.
     */
    public int numIslandsBruteForce(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int rows = grid.length;
        int cols = grid[0].length;
        Set<String> visited = new HashSet<>();
        int count = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1' && !visited.contains(r + "," + c)) {
                    count++;
                    dfsBruteForce(grid, r, c, visited);
                }
            }
        }

        return count;
    }

    private void dfsBruteForce(char[][] grid, int r, int c, Set<String> visited) {
        int rows = grid.length;
        int cols = grid[0].length;

        if (r < 0 || r >= rows || c < 0 || c >= cols || grid[r][c] == '0' || visited.contains(r + "," + c)) {
            return;
        }

        visited.add(r + "," + c);

        dfsBruteForce(grid, r + 1, c, visited);
        dfsBruteForce(grid, r - 1, c, visited);
        dfsBruteForce(grid, r, c + 1, visited);
        dfsBruteForce(grid, r, c - 1, visited);
    }

    /**
     * Optimal Approach: DFS in-place (sinking the island).
     * Time Complexity: O(M * N) where M is the number of rows and N is the number of columns.
     * Space Complexity: O(M * N) worst case for recursion stack if the entire grid is land.
     */
    public int numIslandsOptimal(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        // Make a copy of the grid to avoid modifying the input parameter in-place
        // so that the caller can run both brute force and optimal on the same input data structure.
        char[][] gridCopy = new char[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            gridCopy[i] = grid[i].clone();
        }

        int count = 0;
        for (int r = 0; r < gridCopy.length; r++) {
            for (int c = 0; c < gridCopy[0].length; c++) {
                if (gridCopy[r][c] == '1') {
                    count++;
                    dfsOptimal(gridCopy, r, c);
                }
            }
        }

        return count;
    }

    private void dfsOptimal(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == '0') {
            return;
        }

        grid[r][c] = '0'; // sink the land

        dfsOptimal(grid, r + 1, c);
        dfsOptimal(grid, r - 1, c);
        dfsOptimal(grid, r, c + 1);
        dfsOptimal(grid, r, c - 1);
    }

    public static void main(String[] args) {
        Problem0200_NumberOfIslands solver = new Problem0200_NumberOfIslands();

        char[][] grid = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };

        System.out.println("Number of Islands Test Case:");
        for (char[] row : grid) {
            System.out.println(Arrays.toString(row));
        }

        int bruteResult = solver.numIslandsBruteForce(grid);
        System.out.println("Brute Force Result: " + bruteResult);

        int optimalResult = solver.numIslandsOptimal(grid);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
