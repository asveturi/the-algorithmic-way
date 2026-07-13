package stack_queue;

import java.util.*;

/**
 * LeetCode 71: Simplify Path
 * Category: Stack & Queue
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * We split the path by '/' to get all segments. We maintain a list of directories. We iterate through the segments:
 * - If the segment is "." or empty, we do nothing.
 * - If the segment is "..", we search the list backwards and remove the last element if the list is not empty.
 * - Otherwise, we append the segment.
 * This is similar to a stack but implemented using general list operations, which can be less efficient due to
 * dynamic resizing and linear copy operations in ArrayList.
 *
 * Optimal Algorithm:
 * We use a Deque (Double Ended Queue) as a stack. We split the path by "/" and iterate through each segment.
 * - If the segment is ".." and the stack is not empty, we pop the top element.
 * - If the segment is empty, ".", or "..", we ignore it.
 * - Otherwise, we push the directory segment onto the stack.
 * Finally, we build the canonical path by joining the stack elements from first to last using a StringBuilder.
 */
public class Problem0071_SimplifyPath {

    /**
     * Brute Force Approach: Directory list with manual backwards search and removal.
     * Time Complexity: O(N) where N is the length of the path.
     * Space Complexity: O(N) to store split segments and the list.
     */
    public String simplifyPathBruteForce(String path) {
        String[] segments = path.split("/");
        List<String> dirs = new ArrayList<>();

        for (String segment : segments) {
            if (segment.isEmpty() || segment.equals(".")) {
                continue;
            }
            if (segment.equals("..")) {
                if (!dirs.isEmpty()) {
                    dirs.remove(dirs.size() - 1);
                }
            } else {
                dirs.add(segment);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (String dir : dirs) {
            sb.append("/").append(dir);
        }

        return sb.length() == 0 ? "/" : sb.toString();
    }

    /**
     * Optimal Approach: Stack/Deque based simulation.
     * Time Complexity: O(N) where N is the length of the path.
     * Space Complexity: O(N) for the Deque.
     */
    public String simplifyPathOptimal(String path) {
        Deque<String> stack = new LinkedList<>();
        for (String dir : path.split("/")) {
            if (dir.equals("..")) {
                if (!stack.isEmpty()) {
                    stack.pollLast();
                }
            } else if (!dir.isEmpty() && !dir.equals(".")) {
                stack.addLast(dir);
            }
        }

        StringBuilder res = new StringBuilder();
        for (String dir : stack) {
            res.append("/").append(dir);
        }

        return res.length() == 0 ? "/" : res.toString();
    }

    public static void main(String[] args) {
        Problem0071_SimplifyPath solver = new Problem0071_SimplifyPath();

        String path1 = "/home//foo/";
        String path2 = "/home/user/Documents/../Pictures";
        String path3 = "/../";
        String path4 = "/.../a/../b/c/../d/./";

        System.out.println("Simplify Path Test Case:");
        System.out.println("Path 1: " + path1);
        System.out.println("Path 2: " + path2);
        System.out.println("Path 3: " + path3);
        System.out.println("Path 4: " + path4);

        System.out.println("\n--- Brute Force ---");
        System.out.println("Path 1 simplified: " + solver.simplifyPathBruteForce(path1));
        System.out.println("Path 2 simplified: " + solver.simplifyPathBruteForce(path2));
        System.out.println("Path 3 simplified: " + solver.simplifyPathBruteForce(path3));
        System.out.println("Path 4 simplified: " + solver.simplifyPathBruteForce(path4));

        System.out.println("\n--- Optimal ---");
        System.out.println("Path 1 simplified: " + solver.simplifyPathOptimal(path1));
        System.out.println("Path 2 simplified: " + solver.simplifyPathOptimal(path2));
        System.out.println("Path 3 simplified: " + solver.simplifyPathOptimal(path3));
        System.out.println("Path 4 simplified: " + solver.simplifyPathOptimal(path4));
    }
}
