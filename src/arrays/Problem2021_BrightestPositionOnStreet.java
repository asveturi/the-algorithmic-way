package arrays;

import java.util.*;

/**
 * LeetCode Problem 2021: Brightest Position on Street
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * The maximum brightness must occur at the start of some lamp's range.
 * For each lamp `i`, its range starts at `lights[i][0] - lights[i][1]`.
 * Iterate through all these start positions. For each start position, iterate through all lights
 * to count how many cover this position (i.e., start <= pos <= end).
 * Track the position with the maximum count, resolving ties by choosing the smallest coordinate.
 *
 * Optimal Algorithm:
 * Use the Line Sweep (Difference Array) algorithm.
 * For each light at position `p` and range `r`, it illuminates the interval [p - r, p + r].
 * We can represent this as two events:
 * - A '+1' event at coordinate `p - r` (start of illumination).
 * - A '-1' event at coordinate `p + r + 1` (end of illumination).
 * Put all events into a list and sort them by coordinate.
 * Traverse the sorted events, maintaining a running sum of the current brightness.
 * Track the maximum brightness observed and the smallest coordinate at which it occurs.
 */
public class Problem2021_BrightestPositionOnStreet {

    // Time Complexity: O(N^2) where N is the number of street lights.
    // Space Complexity: O(N) to store the start coordinates.
    public int brightestPositionBruteForce(int[][] lights) {
        int n = lights.length;
        int[] starts = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = lights[i][0] - lights[i][1];
        }

        int maxBrightness = -1;
        int brightestPos = Integer.MAX_VALUE;

        for (int pos : starts) {
            int currentBrightness = 0;
            for (int[] light : lights) {
                int left = light[0] - light[1];
                int right = light[0] + light[1];
                if (pos >= left && pos <= right) {
                    currentBrightness++;
                }
            }

            if (currentBrightness > maxBrightness) {
                maxBrightness = currentBrightness;
                brightestPos = pos;
            } else if (currentBrightness == maxBrightness) {
                brightestPos = Math.min(brightestPos, pos);
            }
        }

        return brightestPos;
    }

    // Time Complexity: O(N log N) where N is the number of street lights, due to sorting the events.
    // Space Complexity: O(N) to store the events.
    public int brightestPositionOptimal(int[][] lights) {
        // Map to store coordinate -> net brightness change at that coordinate
        Map<Integer, Integer> events = new TreeMap<>();

        for (int[] light : lights) {
            int start = light[0] - light[1];
            int end = light[0] + light[1] + 1; // +1 because the range is inclusive of (p + r)

            events.put(start, events.getOrDefault(start, 0) + 1);
            events.put(end, events.getOrDefault(end, 0) - 1);
        }

        int maxBrightness = 0;
        int currentBrightness = 0;
        int brightestPos = Integer.MAX_VALUE;

        // TreeMap keeps the keys sorted automatically
        for (Map.Entry<Integer, Integer> entry : events.entrySet()) {
            currentBrightness += entry.getValue();
            if (currentBrightness > maxBrightness) {
                maxBrightness = currentBrightness;
                brightestPos = entry.getKey();
            }
        }

        return brightestPos;
    }

    public static void main(String[] args) {
        Problem2021_BrightestPositionOnStreet solver = new Problem2021_BrightestPositionOnStreet();
        int[][] lights = {
            {-2, 2}, {4, 3}, {2, 1}
        };

        System.out.println("Lights (position, range): " + Arrays.deepToString(lights));

        int bruteResult = solver.brightestPositionBruteForce(lights);
        System.out.println("Brightest Position (Brute Force): " + bruteResult);

        int optimalResult = solver.brightestPositionOptimal(lights);
        System.out.println("Brightest Position (Optimal): " + optimalResult);
    }
}
