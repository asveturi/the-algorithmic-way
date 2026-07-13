package advanced;

import java.util.*;

/**
 * LeetCode Problem 2251: Number of Flowers in Full Bloom
 * Category: Advanced
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * For each person's arrival time, iterate through all the flowers.
 * Check if the person's arrival time falls within the blooming period of each flower: `start_i <= time <= end_i`.
 * Count the matches for each person.
 * This takes O(P * F) time where P is the number of people and F is the number of flowers.
 * If P and F are large (up to 5 * 10^4), this will TLE.
 *
 * Optimal Algorithm:
 * A flower is in bloom at time `t` if it started blooming at or before `t` and has not finished blooming before `t`.
 * Thus: `in_bloom(t) = (started blooming <= t) - (finished blooming < t)`.
 * 1. Collect all start times of flowers in a list `starts`, and all end times in a list `ends`.
 * 2. Sort both `starts` and `ends` in ascending order.
 * 3. For each person arriving at time `t`:
 *    - Use binary search to find the count of elements in `starts` that are `<= t`.
 *    - Use binary search to find the count of elements in `ends` that are `< t`.
 *    - The difference between these two counts is the number of flowers in bloom at time `t`.
 * This runs in O((F + P) * log F) time and O(F) space.
 */
public class Problem2251_NumberOfFlowersInFullBloom {

    /**
     * Brute Force approach: Double iteration.
     * Time Complexity: O(P * F) - where P is the number of people, F is the number of flowers.
     * Space Complexity: O(1) - neglecting output storage.
     */
    public int[] fullBloomFlowersBruteForce(int[][] flowers, int[] people) {
        int[] result = new int[people.length];
        for (int i = 0; i < people.length; i++) {
            int t = people[i];
            int count = 0;
            for (int[] flower : flowers) {
                if (t >= flower[0] && t <= flower[1]) {
                    count++;
                }
            }
            result[i] = count;
        }
        return result;
    }

    /**
     * Optimal approach: Binary Search on sorted start and end arrays.
     * Time Complexity: O((F + P) * log F) - where F is flowers.length and P is people.length.
     * Space Complexity: O(F) - to store separate lists for start and end times.
     */
    public int[] fullBloomFlowersOptimal(int[][] flowers, int[] people) {
        int n = flowers.length;
        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = flowers[i][0];
            ends[i] = flowers[i][1];
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        int[] result = new int[people.length];
        for (int i = 0; i < people.length; i++) {
            int t = people[i];
            int started = countLessOrEqual(starts, t);
            int ended = countLessThan(ends, t);
            result[i] = started - ended;
        }

        return result;
    }

    // Binary search to find number of elements in arr <= target
    private int countLessOrEqual(int[] arr, int target) {
        int low = 0;
        int high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] <= target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    // Binary search to find number of elements in arr < target
    private int countLessThan(int[] arr, int target) {
        int low = 0;
        int high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < target) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        Problem2251_NumberOfFlowersInFullBloom solution = new Problem2251_NumberOfFlowersInFullBloom();
        int[][] flowers = {{1, 6}, {3, 7}, {9, 12}, {4, 13}};
        int[] people = {2, 3, 7, 11};

        System.out.println("Testing Number of Flowers in Full Bloom:");
        System.out.println("People: " + Arrays.toString(people));
        System.out.println("  Brute Force: " + Arrays.toString(solution.fullBloomFlowersBruteForce(flowers, people)));
        System.out.println("  Optimal:     " + Arrays.toString(solution.fullBloomFlowersOptimal(flowers, people)));
    }
}
