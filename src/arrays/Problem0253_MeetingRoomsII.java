package arrays;

import java.util.*;

/**
 * LeetCode Problem 253: Meeting Rooms II
 * Category: Arrays
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Sort the meetings by start time.
 * Maintain a list of rooms, where each room stores the end time of its last scheduled meeting.
 * For each meeting, iterate through all currently allocated rooms.
 * If we find a room whose end time is less than or equal to the meeting's start time, we can reuse it.
 * Update that room's end time. If no room is free, create a new room and add the meeting's end time.
 *
 * Optimal Algorithm:
 * Sort the meetings by start time.
 * Use a Min-Heap (PriorityQueue) to store the end times of meetings currently in progress.
 * For each meeting, check if the room with the earliest ending meeting (peek of Min-Heap) is free.
 * If its end time is <= current meeting's start time, we can reuse the room; poll the earliest meeting.
 * Then, push the current meeting's end time onto the heap.
 * The size of the heap at the end is the minimum number of rooms required.
 */
public class Problem0253_MeetingRoomsII {

    // Time Complexity: O(N^2) where N is the number of meetings, as we search all rooms for each meeting.
    // Space Complexity: O(N) to store room end times.
    public int minMeetingRoomsBruteForce(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;

        // Sort intervals by start time
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));

        List<Integer> roomEndTimes = new ArrayList<>();

        for (int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];
            boolean roomFound = false;

            // Try to find an existing room that is free
            for (int i = 0; i < roomEndTimes.size(); i++) {
                if (roomEndTimes.get(i) <= start) {
                    roomEndTimes.set(i, end);
                    roomFound = true;
                    break;
                }
            }

            // If no room is free, allocate a new one
            if (!roomFound) {
                roomEndTimes.add(end);
            }
        }

        return roomEndTimes.size();
    }

    // Time Complexity: O(N log N) due to sorting and PQ operations.
    // Space Complexity: O(N) to store elements in the PriorityQueue.
    public int minMeetingRoomsOptimal(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;

        // Sort intervals by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // Min-heap to store the end times of meetings
        PriorityQueue<Integer> allocator = new PriorityQueue<>();

        // Add the first meeting's end time
        allocator.add(intervals[0][1]);

        for (int i = 1; i < intervals.length; i++) {
            // If the room due to free up earliest is free, assign that room to this meeting.
            if (intervals[i][0] >= allocator.peek()) {
                allocator.poll();
            }

            // If a new room is to be assigned, then also we add to the heap,
            // If an old room is assigned, we also add the new end time (since the old one was polled).
            allocator.add(intervals[i][1]);
        }

        return allocator.size();
    }

    public static void main(String[] args) {
        Problem0253_MeetingRoomsII solver = new Problem0253_MeetingRoomsII();
        int[][] intervals = {
            {0, 30}, {5, 10}, {15, 20}
        };

        System.out.println("Intervals: " + Arrays.deepToString(intervals));

        int bruteResult = solver.minMeetingRoomsBruteForce(intervals);
        System.out.println("Min Meeting Rooms (Brute Force): " + bruteResult);

        int optimalResult = solver.minMeetingRoomsOptimal(intervals);
        System.out.println("Min Meeting Rooms (Optimal): " + optimalResult);
    }
}
