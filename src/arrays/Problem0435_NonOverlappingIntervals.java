package arrays;

import java.util.*;

/**
 * LeetCode Problem 435: Non-overlapping Intervals
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Sort the intervals by start time. Use recursion/backtracking to try both options for each interval:
 * 1. Keep the interval (only possible if it does not overlap with the last accepted interval).
 * 2. Remove the interval.
 * Find the minimum removals across all valid non-overlapping configurations.
 *
 * Optimal Algorithm:
 * Use a greedy approach.
 * Sort the intervals by their end times.
 * Sorting by end time ensures that we always pick the interval that ends as early as possible,
 * which leaves the maximum possible room for subsequent intervals.
 * Initialize a count of non-overlapping intervals (or count of removals) and track the end time of the last accepted interval.
 * Iterate through the sorted intervals. If the current interval starts after or at the last accepted interval's end time,
 * accept the current interval and update the last end time.
 * Otherwise, increment the removal count.
 */
public class Problem0435_NonOverlappingIntervals {

    // Time Complexity: O(2^N) where N is the number of intervals, as we branch twice for each interval.
    // Space Complexity: O(N) for the recursion call stack.
    public int eraseOverlapIntervalsBruteForce(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        // Sort by start time to make overlapping checks consistent
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        return backtrack(intervals, 0, -1);
    }

    private int backtrack(int[][] intervals, int index, int prevIdx) {
        if (index == intervals.length) {
            return 0;
        }

        int keep = Integer.MAX_VALUE;
        // Option 1: Keep the interval if it doesn't overlap
        if (prevIdx == -1 || intervals[index][0] >= intervals[prevIdx][1]) {
            keep = backtrack(intervals, index + 1, index);
        }

        // Option 2: Remove the interval (costs 1 removal)
        int remove = 1 + backtrack(intervals, index + 1, prevIdx);

        return Math.min(keep, remove);
    }

    // Time Complexity: O(N log N) where N is the number of intervals, dominated by sorting.
    // Space Complexity: O(1) auxiliary space.
    public int eraseOverlapIntervalsOptimal(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;

        // Sort by end time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 0;
        int end = intervals[0][1];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < end) {
                // Overlap occurs, so we remove the current interval
                count++;
            } else {
                // No overlap, update the end pointer to the end of the current interval
                end = intervals[i][1];
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Problem0435_NonOverlappingIntervals solver = new Problem0435_NonOverlappingIntervals();
        int[][] intervals = {
            {1, 2}, {2, 3}, {3, 4}, {1, 3}
        };

        System.out.println("Intervals: " + Arrays.deepToString(intervals));

        int bruteResult = solver.eraseOverlapIntervalsBruteForce(intervals);
        System.out.println("Min Removals (Brute Force): " + bruteResult);

        int optimalResult = solver.eraseOverlapIntervalsOptimal(intervals);
        System.out.println("Min Removals (Optimal): " + optimalResult);
    }
}
