package design;

import java.util.*;

/**
 * LeetCode Problem 1166: Design File System
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force / Baseline Algorithm:
 * Use a single HashMap to store full paths as keys and their values as values.
 * - createPath(path, value): Extract the parent path by finding the last '/' character.
 *   Check if the path already exists in the map (if so, return false).
 *   Check if the parent path exists in the map (unless the parent is the root "/", which is valid).
 *   If parent exists, insert the path and return true. Otherwise, return false.
 * - get(path): Simply look up the path in the map.
 * This is very clean and simple, but doesn't capture the hierarchical structure of a file system.
 *
 * Optimal Algorithm:
 * Use a Trie (Prefix Tree) structure where each node represents a directory component.
 * - Each node has a map of child components and a value (associated if it's a file/created path).
 * - createPath(path, value): Split the path by '/'. Traverse down the Trie.
 *   If any intermediate component is missing before reaching the last component, it means the parent path
 *   does not exist, so return false. If we reach the last component, insert it. If it already exists, return false.
 * - get(path): Traverse the Trie components. If any component along the path is missing, return -1.
 *   Otherwise, return the value stored at the final node.
 * This represents a real hierarchical filesystem structure.
 */
public class Problem1166_DesignFileSystem {

    // --- Brute Force / Map-Based System ---
    public static class FileSystemBruteForce {
        private final Map<String, Integer> paths;

        public FileSystemBruteForce() {
            this.paths = new HashMap<>();
            // Root path defaults to existing
            this.paths.put("", -1);
        }

        /**
         * Time Complexity: O(L) - where L is the length of the path.
         * Space Complexity: O(L) - to store the new path string.
         */
        public boolean createPath(String path, int value) {
            if (path == null || path.isEmpty() || path.equals("/") || paths.containsKey(path)) {
                return false;
            }

            int lastSlash = path.lastIndexOf('/');
            if (lastSlash <= 0) {
                // Parent is root "/". Root exists by default.
                paths.put(path, value);
                return true;
            }

            String parent = path.substring(0, lastSlash);
            if (!paths.containsKey(parent)) {
                return false; // Parent doesn't exist
            }

            paths.put(path, value);
            return true;
        }

        /**
         * Time Complexity: O(L)
         * Space Complexity: O(1)
         */
        public int get(String path) {
            return paths.getOrDefault(path, -1);
        }
    }

    // --- Optimal / Trie-Based System ---
    static class TrieNode {
        String name;
        int value = -1;
        Map<String, TrieNode> children = new HashMap<>();

        TrieNode(String name) {
            this.name = name;
        }
    }

    public static class FileSystemOptimal {
        private final TrieNode root;

        public FileSystemOptimal() {
            this.root = new TrieNode("");
        }

        /**
         * Time Complexity: O(L) - where L is the length of the path.
         * Space Complexity: O(L) - to store new components in the Trie.
         */
        public boolean createPath(String path, int value) {
            if (path == null || path.isEmpty() || path.equals("/")) {
                return false;
            }

            String[] components = path.split("/");
            TrieNode curr = root;

            // Traverse to the parent of the target path
            for (int i = 1; i < components.length - 1; i++) {
                String component = components[i];
                if (!curr.children.containsKey(component)) {
                    return false; // Parent does not exist
                }
                curr = curr.children.get(component);
            }

            String lastComponent = components[components.length - 1];
            if (curr.children.containsKey(lastComponent)) {
                return false; // Path already exists
            }

            TrieNode newNode = new TrieNode(lastComponent);
            newNode.value = value;
            curr.children.put(lastComponent, newNode);
            return true;
        }

        /**
         * Time Complexity: O(L) - where L is the length of the path.
         * Space Complexity: O(1)
         */
        public int get(String path) {
            if (path == null || path.isEmpty() || path.equals("/")) {
                return -1;
            }

            String[] components = path.split("/");
            TrieNode curr = root;

            for (int i = 1; i < components.length; i++) {
                String component = components[i];
                if (!curr.children.containsKey(component)) {
                    return -1;
                }
                curr = curr.children.get(component);
            }

            return curr.value;
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing Design File System (Map vs Trie):");

        FileSystemBruteForce fsBF = new FileSystemBruteForce();
        System.out.println("BF Create /a: " + fsBF.createPath("/a", 1)); // true
        System.out.println("BF Create /a/b: " + fsBF.createPath("/a/b", 2)); // true
        System.out.println("BF Get /a/b: " + fsBF.get("/a/b")); // 2
        System.out.println("BF Create /c/d: " + fsBF.createPath("/c/d", 3)); // false (parent /c doesn't exist)
        System.out.println("BF Get /c/d: " + fsBF.get("/c/d")); // -1

        System.out.println("-------------------------");

        FileSystemOptimal fsOpt = new FileSystemOptimal();
        System.out.println("Opt Create /a: " + fsOpt.createPath("/a", 1)); // true
        System.out.println("Opt Create /a/b: " + fsOpt.createPath("/a/b", 2)); // true
        System.out.println("Opt Get /a/b: " + fsOpt.get("/a/b")); // 2
        System.out.println("Opt Create /c/d: " + fsOpt.createPath("/c/d", 3)); // false (parent /c doesn't exist)
        System.out.println("Opt Get /c/d: " + fsOpt.get("/c/d")); // -1
    }
}
