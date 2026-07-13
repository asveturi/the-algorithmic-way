package graphs;

import java.util.*;

/**
 * LeetCode 733: Flood Fill
 * Category: Graphs
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Breadth-First Search (BFS) using an auxiliary 2D boolean matrix to track visited states. We add coordinates to a queue,
 * process neighbors one by one, and change their color. This is considered brute force because it incurs additional O(M * N)
 * space overhead for queue nodes and the visited matrix.
 *
 * Optimal Algorithm:
 * Depth-First Search (DFS) in-place. We check if the starting pixel's color is already equal to the target color.
 * If not, we recursively perform DFS in the four cardinal directions, modifying the cell's color in-place.
 * This does not use any additional data structures, using only O(M * N) space for the call stack in the worst case.
 */
public class Problem0733_FloodFill {

    /**
     * Brute Force Approach: BFS with a visited tracking matrix.
     * Time Complexity: O(M * N) where M is the number of rows and N is the number of columns.
     * Space Complexity: O(M * N) for the BFS queue and the visited matrix.
     */
    public int[][] floodFillBruteForce(int[][] image, int sr, int sc, int color) {
        int rows = image.length;
        int cols = image[0].length;
        int originalColor = image[sr][sc];
        
        // Deep copy of image so we don't modify the original for the optimal test run.
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            result[i] = image[i].clone();
        }

        if (originalColor == color) {
            return result;
        }

        Queue<int[]> queue = new LinkedList<>();
        boolean[][] visited = new boolean[rows][cols];

        queue.offer(new int[]{sr, sc});
        visited[sr][sc] = true;

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0];
            int c = curr[1];
            result[r][c] = color;

            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && !visited[nr][nc] && result[nr][nc] == originalColor) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc});
                }
            }
        }

        return result;
    }

    /**
     * Optimal Approach: Recursive DFS in-place without auxiliary visited structures.
     * Time Complexity: O(M * N) where M is the number of rows and N is the number of columns.
     * Space Complexity: O(M * N) in the worst case for the recursion stack.
     */
    public int[][] floodFillOptimal(int[][] image, int sr, int sc, int color) {
        int rows = image.length;
        int cols = image[0].length;
        
        // Deep copy of image to prevent side effects.
        int[][] result = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            result[i] = image[i].clone();
        }

        int originalColor = result[sr][sc];
        if (originalColor != color) {
            dfs(result, sr, sc, originalColor, color);
        }
        return result;
    }

    private void dfs(int[][] image, int r, int c, int originalColor, int newColor) {
        if (r < 0 || r >= image.length || c < 0 || c >= image[0].length || image[r][c] != originalColor) {
            return;
        }

        image[r][c] = newColor;

        dfs(image, r + 1, c, originalColor, newColor);
        dfs(image, r - 1, c, originalColor, newColor);
        dfs(image, r, c + 1, originalColor, newColor);
        dfs(image, r, c - 1, originalColor, newColor);
    }

    public static void main(String[] args) {
        Problem0733_FloodFill solver = new Problem0733_FloodFill();

        int[][] image = {
            {1, 1, 1},
            {1, 1, 0},
            {1, 0, 1}
        };
        int sr = 1, sc = 1, newColor = 2;

        System.out.println("Flood Fill Test Case:");
        System.out.println("Original Image:");
        for (int[] row : image) {
            System.out.println(Arrays.toString(row));
        }

        int[][] bruteResult = solver.floodFillBruteForce(image, sr, sc, newColor);
        System.out.println("\nBrute Force Result:");
        for (int[] row : bruteResult) {
            System.out.println(Arrays.toString(row));
        }

        int[][] optimalResult = solver.floodFillOptimal(image, sr, sc, newColor);
        System.out.println("\nOptimal Result:");
        for (int[] row : optimalResult) {
            System.out.println(Arrays.toString(row));
        }
    }
}
