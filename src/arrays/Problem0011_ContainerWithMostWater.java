package arrays;

import java.util.*;

/**
 * LeetCode Problem 11: Container With Most Water
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Check every possible pair of vertical lines and calculate the volume of water they can contain.
 * The area is determined by the distance between the two lines multiplied by the height of the shorter line.
 * Keep track of the maximum area found across all pairs.
 *
 * Optimal Algorithm:
 * Use a two-pointer approach, with one pointer at the beginning (left) and one at the end (right) of the line list.
 * Calculate the area between the lines at the two pointers, and update the maximum area.
 * Since the area is limited by the shorter line, moving the pointer at the taller line inward cannot increase the area.
 * Therefore, we move the pointer at the shorter line inward to potentially find a taller line.
 * Repeat this process until the pointers meet.
 */
public class Problem0011_ContainerWithMostWater {

    // Time Complexity: O(N^2) where N is the number of vertical lines.
    // Space Complexity: O(1) as no extra space is used.
    public int maxAreaBruteForce(int[] height) {
        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int currentArea = Math.min(height[i], height[j]) * (j - i);
                maxArea = Math.max(maxArea, currentArea);
            }
        }
        return maxArea;
    }

    // Time Complexity: O(N) where N is the number of vertical lines.
    // Space Complexity: O(1) as no extra space is used.
    public int maxAreaOptimal(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        while (left < right) {
            int currentArea = Math.min(height[left], height[right]) * (right - left);
            maxArea = Math.max(maxArea, currentArea);
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        Problem0011_ContainerWithMostWater solver = new Problem0011_ContainerWithMostWater();
        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        System.out.println("Input Height Array: " + Arrays.toString(height));

        int bruteForceResult = solver.maxAreaBruteForce(height);
        System.out.println("Brute Force Max Area: " + bruteForceResult);

        int optimalResult = solver.maxAreaOptimal(height);
        System.out.println("Optimal Max Area: " + optimalResult);
    }
}
