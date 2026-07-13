package stack_queue;

import java.util.*;

/**
 * LeetCode 84: Largest Rectangle in Histogram
 * Category: Stack & Queue
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * We consider every possible pair of bars as boundaries of the rectangle. For each pair (i, j) with 0 <= i <= j < N,
 * we find the minimum height among the bars from index i to j. The area of the rectangle is then min_height * (j - i + 1).
 * We track and return the maximum area found. This requires checking O(N^2) pairs.
 *
 * Optimal Algorithm:
 * Monotonic Stack. We maintain a stack storing indices of the heights in an increasing order of their values.
 * We iterate through the heights (including a virtual bar of height 0 at the end). At each bar:
 * - If the current bar is shorter than the bar at the stack's top index, we pop the top index.
 * - The popped bar represents the height of a rectangle.
 * - The width of this rectangle is the distance between the current index and the new top index in the stack (or -1 if stack is empty).
 * - We compute the area and update the max area.
 * - We repeat this until the current bar is no longer shorter than the top of the stack, then push the current index.
 */
public class Problem0084_LargestRectangleInHistogram {

    /**
     * Brute Force Approach: Check all pairs of bars and find the min height between them.
     * Time Complexity: O(N^2) where N is the number of bars.
     * Space Complexity: O(1) auxiliary space.
     */
    public int largestRectangleAreaBruteForce(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }

        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i < n; i++) {
            int minHeight = Integer.MAX_VALUE;
            for (int j = i; j < n; j++) {
                minHeight = Math.min(minHeight, heights[j]);
                int area = minHeight * (j - i + 1);
                maxArea = Math.max(maxArea, area);
            }
        }

        return maxArea;
    }

    /**
     * Optimal Approach: Monotonic increasing stack.
     * Time Complexity: O(N) where N is the number of bars, since each element is pushed and popped at most once.
     * Space Complexity: O(N) for the stack.
     */
    public int largestRectangleAreaOptimal(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }

        Stack<Integer> stack = new Stack<>();
        int maxArea = 0;
        int n = heights.length;

        for (int i = 0; i <= n; i++) {
            // Treat the index n as a bar with height 0 to flush the remaining elements in the stack
            int currentHeight = (i == n) ? 0 : heights[i];

            while (!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = stack.isEmpty() ? i : i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        return maxArea;
    }

    public static void main(String[] args) {
        Problem0084_LargestRectangleInHistogram solver = new Problem0084_LargestRectangleInHistogram();

        int[] heights = {2, 1, 5, 6, 2, 3};

        System.out.println("Largest Rectangle in Histogram Test Case:");
        System.out.println("Heights: " + Arrays.toString(heights));

        int bruteResult = solver.largestRectangleAreaBruteForce(heights);
        System.out.println("Brute Force Result: " + bruteResult);

        int optimalResult = solver.largestRectangleAreaOptimal(heights);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
