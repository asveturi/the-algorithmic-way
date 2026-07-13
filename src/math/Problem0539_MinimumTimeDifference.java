package math;

import java.util.*;

/**
 * LeetCode Problem 539: Minimum Time Difference
 * Category: Math
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * For each time point, compare it with every other time point in the list.
 * Convert both time points to minutes from 00:00, and calculate the absolute difference.
 * Since time wraps around a 24-hour clock (1440 minutes), the difference between time A and B is min(|A - B|, 1440 - |A - B|).
 * Track the minimum difference found.
 *
 * Optimal Algorithm:
 * 1. Pigeonhole Principle: There are only 24 * 60 = 1440 possible unique minute representation values.
 *    If the list contains more than 1440 time points, there must be a duplicate, meaning the minimum difference is 0.
 * 2. Convert all time points to minutes from 00:00 (integer values in [0, 1439]).
 * 3. Sort the list of minutes.
 * 4. Find the minimum difference between adjacent times.
 * 5. Compare the difference between the first and the last time point by wrapping around: `(first + 1440) - last`.
 * 6. Return the overall minimum difference.
 */
public class Problem0539_MinimumTimeDifference {

    /**
     * Brute Force approach: Compare all pairs.
     * Time Complexity: O(N^2) - where N is the number of time points.
     * Space Complexity: O(1) - or O(N) to store time conversions.
     */
    public int findMinDifferenceBruteForce(List<String> timePoints) {
        int n = timePoints.size();
        int[] minutes = new int[n];
        for (int i = 0; i < n; i++) {
            minutes[i] = convertToMinutes(timePoints.get(i));
        }

        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int diff = Math.abs(minutes[i] - minutes[j]);
                diff = Math.min(diff, 1440 - diff);
                minDiff = Math.min(minDiff, diff);
            }
        }
        return minDiff;
    }

    /**
     * Optimal approach: Sorting with Pigeonhole Principle.
     * Time Complexity: O(N log N) or O(N + K) where K = 1440. Since N is capped at 1440, it is O(1) practically.
     * Space Complexity: O(N) or O(K) where K = 1440. Since N is capped at 1440, it is O(1) practically.
     */
    public int findMinDifferenceOptimal(List<String> timePoints) {
        // Pigeonhole Principle
        if (timePoints.size() > 1440) {
            return 0;
        }

        boolean[] minutesSeen = new boolean[1440];
        for (String time : timePoints) {
            int mins = convertToMinutes(time);
            if (minutesSeen[mins]) {
                return 0; // Duplicate time found
            }
            minutesSeen[mins] = true;
        }

        int prev = -1;
        int first = -1;
        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i < 1440; i++) {
            if (minutesSeen[i]) {
                if (first == -1) {
                    first = i;
                }
                if (prev != -1) {
                    minDiff = Math.min(minDiff, i - prev);
                }
                prev = i;
            }
        }

        // Circular difference between the last and the first time point
        minDiff = Math.min(minDiff, (first + 1440) - prev);

        return minDiff;
    }

    private int convertToMinutes(String time) {
        int hours = Integer.parseInt(time.substring(0, 2));
        int minutes = Integer.parseInt(time.substring(3, 5));
        return hours * 60 + minutes;
    }

    public static void main(String[] args) {
        Problem0539_MinimumTimeDifference solution = new Problem0539_MinimumTimeDifference();
        List<String> timePoints1 = Arrays.asList("23:59", "00:00");
        List<String> timePoints2 = Arrays.asList("00:00", "23:59", "12:30", "12:35");

        System.out.println("Testing Minimum Time Difference:");
        System.out.println("Input: " + timePoints1);
        System.out.println("  Brute Force: " + solution.findMinDifferenceBruteForce(timePoints1));
        System.out.println("  Optimal:     " + solution.findMinDifferenceOptimal(timePoints1));

        System.out.println("Input: " + timePoints2);
        System.out.println("  Brute Force: " + solution.findMinDifferenceBruteForce(timePoints2));
        System.out.println("  Optimal:     " + solution.findMinDifferenceOptimal(timePoints2));
    }
}
