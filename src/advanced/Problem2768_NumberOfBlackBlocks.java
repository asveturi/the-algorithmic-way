package advanced;

import java.util.*;

/**
 * LeetCode Problem 2768: Number of Black Blocks
 * Category: Advanced
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Store all black cell coordinates in a HashSet for O(1) lookups.
 * Iterate through all possible (m - 1) * (n - 1) blocks in the grid.
 * For each block with top-left coordinate (r, c), check its 4 cells: (r, c), (r+1, c), (r, c+1), and (r+1, c+1).
 * Count how many of these are in the set. Increment the corresponding count in our output array.
 * This takes O(M * N) time. For M, N up to 10^5, M * N is 10^10, which will exceed time limits.
 *
 * Optimal Algorithm:
 * Rather than visiting every block, we only focus on blocks that contain at least one black cell.
 * Each black cell at (r, c) can contribute to at most four 2x2 blocks.
 * These blocks are uniquely identified by their top-left coordinates:
 *   1. (r - 1, c - 1)
 *   2. (r - 1, c)
 *   3. (r, c - 1)
 *   4. (r, c)
 * For each black cell, we find all valid top-left coordinates (br, bc) such that 0 <= br < m - 1 and 0 <= bc < n - 1.
 * We count the occurrences of each block using a Hash Map with a serialized key: `(long) br * n + bc`.
 * The value in the map is the number of black cells in that block (ranging from 1 to 4).
 * Finally:
 *   - ans[1..4] is populated from the counts in the map.
 *   - The number of blocks with 0 black cells, ans[0], is: `(m - 1) * (n - 1) - (ans[1] + ans[2] + ans[3] + ans[4])`.
 * This runs in O(K) time and space, where K is coordinates.length.
 */
public class Problem2768_NumberOfBlackBlocks {

    /**
     * Brute Force approach: Iterate through all possible blocks.
     * Time Complexity: O(M * N + K) - where M and N are grid dimensions, K is coordinates.length.
     * Space Complexity: O(K) - to store coordinates in a Set.
     */
    public long[] countBlackBlocksBruteForce(int m, int n, int[][] coordinates) {
        long[] ans = new long[5];
        Set<String> blackCells = new HashSet<>();
        for (int[] cell : coordinates) {
            blackCells.add(cell[0] + "," + cell[1]);
        }

        for (int r = 0; r < m - 1; r++) {
            for (int c = 0; c < n - 1; c++) {
                int count = 0;
                if (blackCells.contains(r + "," + c)) count++;
                if (blackCells.contains((r + 1) + "," + c)) count++;
                if (blackCells.contains(r + "," + (c + 1))) count++;
                if (blackCells.contains((r + 1) + "," + (c + 1))) count++;
                ans[count]++;
            }
        }
        return ans;
    }

    /**
     * Optimal approach: Focus only on blocks containing at least one black cell using a Map.
     * Time Complexity: O(K) - where K is coordinates.length.
     * Space Complexity: O(K) - to store block frequencies in the map.
     */
    public long[] countBlackBlocksOptimal(int m, int n, int[][] coordinates) {
        long[] ans = new long[5];
        Map<Long, Integer> blockCounts = new HashMap<>();

        for (int[] cell : coordinates) {
            int r = cell[0];
            int c = cell[1];

            // A black cell can belong to 4 blocks:
            // 1. Top-left is (r-1, c-1)
            // 2. Top-left is (r-1, c)
            // 3. Top-left is (r, c-1)
            // 4. Top-left is (r, c)
            for (int dr = -1; dr <= 0; dr++) {
                for (int dc = -1; dc <= 0; dc++) {
                    int br = r + dr;
                    int bc = c + dc;

                    // Validate block boundary
                    if (br >= 0 && br < m - 1 && bc >= 0 && bc < n - 1) {
                        long key = (long) br * n + bc;
                        blockCounts.put(key, blockCounts.getOrDefault(key, 0) + 1);
                    }
                }
            }
        }

        // Count blocks with 1, 2, 3, 4 black cells
        for (int count : blockCounts.values()) {
            ans[count]++;
        }

        // The rest of the blocks have 0 black cells
        long totalBlocks = (long) (m - 1) * (n - 1);
        long nonZeroBlocks = ans[1] + ans[2] + ans[3] + ans[4];
        ans[0] = totalBlocks - nonZeroBlocks;

        return ans;
    }

    public static void main(String[] args) {
        Problem2768_NumberOfBlackBlocks solution = new Problem2768_NumberOfBlackBlocks();
        int m = 3, n = 3;
        int[][] coordinates = {{0, 0}, {1, 1}, {0, 2}};

        System.out.println("Testing Number of Black Blocks:");
        System.out.println("Grid: " + m + "x" + n + ", Black cells: " + Arrays.deepToString(coordinates));
        System.out.println("  Brute Force: " + Arrays.toString(solution.countBlackBlocksBruteForce(m, n, coordinates)));
        System.out.println("  Optimal:     " + Arrays.toString(solution.countBlackBlocksOptimal(m, n, coordinates)));
    }
}
