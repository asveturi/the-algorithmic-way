package design;

import java.util.*;

/**
 * LeetCode Problem 2502: Design Memory Allocator
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Maintain a simple integer array of size `n` representing the memory slots.
 * - allocate(size, mID): Use a nested loop to find the first block of `size` contiguous free memory
 *   (i.e., slots containing 0). Fill those slots with `mID` and return the starting index.
 *   This is O(N) where N is the size of memory.
 * - freeMemory(mID): Loop through the entire array. If a slot matches `mID`, reset it to 0
 *   and increment the freed count.
 *   This is always O(N) because it scans the entire array.
 *
 * Optimal Algorithm:
 * Maintain the memory array, but optimize the `freeMemory` operation by keeping track of all
 * allocated segments for each `mID` in a Map of `mID` -> `List of Intervals` (where an interval is [start, end]).
 * - allocate(size, mID): Scan the memory array to find the leftmost contiguous free block of size `size`.
 *   If found, mark the array slot values as `mID`, add the [start, start + size - 1] interval to the map
 *   for this `mID`, and return the start index.
 * - freeMemory(mID): Retrieve the list of intervals for `mID` from the map. For each interval,
 *   set those slots in the memory array back to 0. The number of freed blocks is the sum of lengths
 *   of all these intervals. Remove the entry from the map.
 * This runs `freeMemory` in O(allocated segments of mID) time rather than O(N), which is much faster when
 * memory size N is large and allocations are sparse.
 */
public class Problem2502_DesignMemoryAllocator {

    // --- Brute Force Allocator ---
    public static class AllocatorBruteForce {
        private final int[] memory;
        private final int n;

        public AllocatorBruteForce(int n) {
            this.memory = new int[n];
            this.n = n;
        }

        /**
         * Time Complexity: O(N)
         * Space Complexity: O(1)
         */
        public int allocate(int size, int mID) {
            int consecutiveFree = 0;
            for (int i = 0; i < n; i++) {
                if (memory[i] == 0) {
                    consecutiveFree++;
                    if (consecutiveFree == size) {
                        int startIdx = i - size + 1;
                        for (int j = startIdx; j <= i; j++) {
                            memory[j] = mID;
                        }
                        return startIdx;
                    }
                } else {
                    consecutiveFree = 0;
                }
            }
            return -1;
        }

        /**
         * Time Complexity: O(N)
         * Space Complexity: O(1)
         */
        public int freeMemory(int mID) {
            int freed = 0;
            for (int i = 0; i < n; i++) {
                if (memory[i] == mID) {
                    memory[i] = 0;
                    freed++;
                }
            }
            return freed;
        }
    }

    // --- Optimal Allocator ---
    public static class AllocatorOptimal {
        private final int[] memory;
        private final int n;
        private final Map<Integer, List<int[]>> allocations;

        public AllocatorOptimal(int n) {
            this.memory = new int[n];
            this.n = n;
            this.allocations = new HashMap<>();
        }

        /**
         * Time Complexity: O(N) - to search the leftmost contiguous block.
         * Space Complexity: O(1)
         */
        public int allocate(int size, int mID) {
            int consecutiveFree = 0;
            for (int i = 0; i < n; i++) {
                if (memory[i] == 0) {
                    consecutiveFree++;
                    if (consecutiveFree == size) {
                        int startIdx = i - size + 1;
                        for (int j = startIdx; j <= i; j++) {
                            memory[j] = mID;
                        }
                        allocations.computeIfAbsent(mID, k -> new ArrayList<>()).add(new int[]{startIdx, i});
                        return startIdx;
                    }
                } else {
                    consecutiveFree = 0;
                }
            }
            return -1;
        }

        /**
         * Time Complexity: O(M) - where M is the number of blocks allocated to mID (typically M << N).
         * Space Complexity: O(1)
         */
        public int freeMemory(int mID) {
            if (!allocations.containsKey(mID)) {
                return 0;
            }
            int freed = 0;
            List<int[]> intervals = allocations.get(mID);
            for (int[] interval : intervals) {
                int start = interval[0];
                int end = interval[1];
                for (int i = start; i <= end; i++) {
                    memory[i] = 0;
                }
                freed += (end - start + 1);
            }
            allocations.remove(mID);
            return freed;
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing Design Memory Allocator:");

        AllocatorOptimal allocator = new AllocatorOptimal(10);
        System.out.println("allocate(1, 1): " + allocator.allocate(1, 1)); // 0
        System.out.println("allocate(1, 2): " + allocator.allocate(1, 2)); // 1
        System.out.println("allocate(1, 3): " + allocator.allocate(1, 3)); // 2
        System.out.println("freeMemory(2): " + allocator.freeMemory(2));   // 1
        System.out.println("allocate(3, 4): " + allocator.allocate(3, 4)); // 3 (not 1 because size is 3)
        System.out.println("allocate(1, 1): " + allocator.allocate(1, 1)); // 1 (takes the leftmost free slot 1)
        System.out.println("allocate(1, 1): " + allocator.allocate(1, 1)); // 6
        System.out.println("freeMemory(1): " + allocator.freeMemory(1));   // 3 (slots 0, 1, 6)
        System.out.println("allocate(10, 2): " + allocator.allocate(10, 2)); // -1 (not enough free space)
    }
}
