package trees;

import java.util.*;

/**
 * LeetCode 257: Binary Tree Paths
 * Category: trees
 * Difficulty: Easy
 * 
 * Brute Force Algorithm (Iterative BFS with Path Strings):
 * - Use a Queue for nodes and another parallel Queue for the corresponding paths.
 * - Enqueue the root node and its string representation ("root.val").
 * - While the queue is not empty, dequeue a node and its path.
 * - If the node is a leaf (no left or right child), add the path to the result.
 * - If the node has a left/right child, enqueue the child and the updated path (path + "->" + child.val).
 * - This creates many intermediate string objects, increasing memory footprint.
 * 
 * Optimal Algorithm (DFS with Backtracking via StringBuilder):
 * - Use DFS recursion to traverse from root to leaves.
 * - Use a single StringBuilder to build the path, appending the node's value (and "->" if not the root).
 * - Keep track of the StringBuilder length before appending so we can easily backtrack (reset the length) 
 *   when returning from recursive calls.
 * - If we reach a leaf node, convert the StringBuilder to a string and add it to our results list.
 */
public class Problem0257_BinaryTreePaths {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // Time Complexity: O(N * H) where N is the number of nodes and H is the height of the tree (due to string copy operations).
    // Space Complexity: O(N * H) to store paths for all nodes in the BFS queue.
    public static List<String> binaryTreePathsBruteForce(TreeNode root) {
        List<String> paths = new ArrayList<>();
        if (root == null) return paths;
        
        Queue<TreeNode> nodeQueue = new LinkedList<>();
        Queue<String> pathQueue = new LinkedList<>();
        
        nodeQueue.add(root);
        pathQueue.add(String.valueOf(root.val));
        
        while (!nodeQueue.isEmpty()) {
            TreeNode node = nodeQueue.poll();
            String path = pathQueue.poll();
            
            if (node.left == null && node.right == null) {
                paths.add(path);
            }
            if (node.left != null) {
                nodeQueue.add(node.left);
                pathQueue.add(path + "->" + node.left.val);
            }
            if (node.right != null) {
                nodeQueue.add(node.right);
                pathQueue.add(path + "->" + node.right.val);
            }
        }
        
        return paths;
    }

    // Time Complexity: O(N) where N is the number of nodes, since we visit each node exactly once.
    // Space Complexity: O(H) where H is the height of the tree, representing the recursion stack and path buffer.
    public static List<String> binaryTreePathsOptimal(TreeNode root) {
        List<String> paths = new ArrayList<>();
        if (root == null) return paths;
        dfs(root, new StringBuilder(), paths);
        return paths;
    }

    private static void dfs(TreeNode node, StringBuilder sb, List<String> paths) {
        int len = sb.length();
        if (len > 0) {
            sb.append("->");
        }
        sb.append(node.val);
        
        if (node.left == null && node.right == null) {
            paths.add(sb.toString());
        } else {
            if (node.left != null) {
                dfs(node.left, sb, paths);
            }
            if (node.right != null) {
                dfs(node.right, sb, paths);
            }
        }
        
        // Backtrack
        sb.setLength(len);
    }

    public static void main(String[] args) {
        // Construct tree:
        //      1
        //    /   \
        //   2     3
        //    \
        //     5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);

        System.out.println("Tree: 1 -> left: 2 (right: 5), right: 3");
        System.out.println("Brute Force Paths: " + binaryTreePathsBruteForce(root));
        System.out.println("Optimal Paths:     " + binaryTreePathsOptimal(root));
        System.out.println();

        // Construct tree: single node
        TreeNode single = new TreeNode(1);
        System.out.println("Tree: 1");
        System.out.println("Brute Force Paths: " + binaryTreePathsBruteForce(single));
        System.out.println("Optimal Paths:     " + binaryTreePathsOptimal(single));
    }
}
