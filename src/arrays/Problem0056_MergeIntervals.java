package arrays;

import java.util.*;

/**
 * LeetCode Problem 56: Merge Intervals
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Sort the intervals based on their start values.
 * Use a nested loop to check and merge intervals.
 * For each interval, compare it with all subsequent intervals to see if they overlap.
 * If they do, merge them (update the current interval's end) and mark the merged intervals as processed.
 * Repeat this process for all unmerged intervals.
 *
 * Optimal Algorithm:
 * Sort the intervals based on their start values.
 * Initialize a list of merged intervals. Iterate through the sorted intervals.
 * For each interval, if the merged list is empty or the current interval does not overlap with the last interval in the merged list
 * (i.e., current start > last merged end), simply add the current interval to the list.
 * Otherwise, there is an overlap. Merge them by updating the end of the last interval in the merged list
 * to be the maximum of the last merged end and the current interval's end.
 */
public class Problem0056_MergeIntervals {

    // Time Complexity: O(N^2) in the worst case due to the nested merging steps after sorting.
    // Space Complexity: O(N) for storing the result and keeping track of merged states.
    public int[][] mergeBruteForce(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;

        // Sort by start time
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<int[]> merged = new ArrayList<>();
        boolean[] isMerged = new boolean[intervals.length];

        for (int i = 0; i < intervals.length; i++) {
            if (isMerged[i]) continue;

            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];

            for (int j = i + 1; j < intervals.length; j++) {
                if (intervals[j][0] <= currentEnd) {
                    currentEnd = Math.max(currentEnd, intervals[j][1]);
                    isMerged[j] = true;
                }
            }
            merged.add(new int[]{currentStart, currentEnd});
        }

        return merged.toArray(new int[merged.size()][]);
    }

    // Time Complexity: O(N log N) where N is the number of intervals, dominated by sorting.
    // Space Complexity: O(N) for the list used to store the merged intervals.
    public int[][] mergeOptimal(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;

        // Sort intervals by their start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        for (int[] interval : intervals) {
            // If list is empty or no overlap, add the current interval
            if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                merged.add(interval);
            } else {
                // There is an overlap, merge the current and previous interval
                merged.get(merged.size() - 1)[1] = Math.max(merged.get(merged.size() - 1)[1], interval[1]);
            }
        }

        return merged.toArray(new int[merged.size()][]);
    }

    public static void main(String[] args) {
        Problem0056_MergeIntervals solver = new Problem0056_MergeIntervals();
        int[][] intervals = {
            {1, 3}, {2, 6}, {8, 10}, {15, 18}
        };

        System.out.println("Original Intervals: " + Arrays.deepToString(intervals));

        int[][] bruteResult = solver.mergeBruteForce(intervals);
        System.out.println("Merged Intervals (Brute Force): " + Arrays.deepToString(bruteResult));

        int[][] optimalResult = solver.mergeOptimal(intervals);
        System.out.println("Merged Intervals (Optimal): " + Arrays.deepToString(optimalResult));
    }
}
