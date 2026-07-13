package graphs;

import java.util.*;

/**
 * LeetCode 1743: Restore the Array From Adjacent Pairs
 * Category: Graphs
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * We construct the adjacency list representing the graph of elements. Then, we start a backtracking DFS from every
 * node in the graph, searching for a path that visits all N nodes exactly once. This is general Hamiltonian Path search
 * on the graph and does not exploit the degree property of line graphs, leading to exponential time complexity in worst-case
 * cyclic graphs or O(N^2) for lines if done poorly.
 *
 * Optimal Algorithm:
 * Since the original array is linear, the reconstructed graph must be a line graph. In any line graph, there are exactly
 * two nodes (the head and the tail) that have a degree of 1. All other internal nodes have a degree of 2.
 * We can build the adjacency list, find a node with degree 1 to act as the start node, and traverse linearly. At each step,
 * we move to the neighbor that hasn't been visited yet. This runs in linear time.
 */
public class Problem1743_RestoreArrayFromAdjacentPairs {

    /**
     * Brute Force Approach: Hamiltonian path search using backtracking DFS from every potential start node.
     * Time Complexity: O(N^2) for a line graph if we start at the middle, or O(N!) in worst-case dense graphs.
     * Space Complexity: O(N) for the adjacency list and recursion stack.
     */
    public int[] restoreArrayBruteForce(int[][] adjacentPairs) {
        int n = adjacentPairs.length + 1;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] pair : adjacentPairs) {
            adj.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            adj.computeIfAbsent(pair[1], k -> new ArrayList<>()).add(pair[0]);
        }

        Set<Integer> visited = new HashSet<>();
        List<Integer> path = new ArrayList<>();

        // Try starting from every possible node
        for (int start : adj.keySet()) {
            path.add(start);
            visited.add(start);
            if (dfsBacktrack(start, adj, visited, path, n)) {
                int[] result = new int[n];
                for (int i = 0; i < n; i++) {
                    result[i] = path.get(i);
                }
                return result;
            }
            visited.remove(start);
            path.remove(path.size() - 1);
        }

        return new int[0];
    }

    private boolean dfsBacktrack(int curr, Map<Integer, List<Integer>> adj, Set<Integer> visited,
                                 List<Integer> path, int n) {
        if (path.size() == n) {
            return true;
        }

        for (int neighbor : adj.get(curr)) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                path.add(neighbor);
                if (dfsBacktrack(neighbor, adj, visited, path, n)) {
                    return true;
                }
                path.remove(path.size() - 1);
                visited.remove(neighbor);
            }
        }
        return false;
    }

    /**
     * Optimal Approach: Degree-1 initialization and linear traversal.
     * Time Complexity: O(N) to build the graph, locate the start, and traverse.
     * Space Complexity: O(N) for the adjacency list and the result array.
     */
    public int[] restoreArrayOptimal(int[][] adjacentPairs) {
        int n = adjacentPairs.length + 1;
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int[] pair : adjacentPairs) {
            adj.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            adj.computeIfAbsent(pair[1], k -> new ArrayList<>()).add(pair[0]);
        }

        // Find a node with degree 1 (this must be either the start or end of the array)
        int start = 0;
        for (Map.Entry<Integer, List<Integer>> entry : adj.entrySet()) {
            if (entry.getValue().size() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[] result = new int[n];
        result[0] = start;
        result[1] = adj.get(start).get(0);

        for (int i = 2; i < n; i++) {
            List<Integer> neighbors = adj.get(result[i - 1]);
            // The next element is the neighbor that is not the previous element (result[i - 2])
            result[i] = neighbors.get(0) == result[i - 2] ? neighbors.get(1) : neighbors.get(0);
        }

        return result;
    }

    public static void main(String[] args) {
        Problem1743_RestoreArrayFromAdjacentPairs solver = new Problem1743_RestoreArrayFromAdjacentPairs();

        int[][] adjacentPairs = {{2, 1}, {3, 4}, {3, 2}};

        System.out.println("Restore Array Test Case:");
        System.out.print("Adjacent Pairs: ");
        for (int[] pair : adjacentPairs) {
            System.out.print(Arrays.toString(pair) + " ");
        }
        System.out.println();

        int[] bruteResult = solver.restoreArrayBruteForce(adjacentPairs);
        System.out.println("Brute Force Result: " + Arrays.toString(bruteResult));

        int[] optimalResult = solver.restoreArrayOptimal(adjacentPairs);
        System.out.println("Optimal Result: " + Arrays.toString(optimalResult));
    }
}
