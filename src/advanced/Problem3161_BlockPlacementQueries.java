package advanced;

import java.util.*;

/**
 * LeetCode Problem 3161: Block Placement Queries
 * Category: Advanced
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * Maintain a sorted list or TreeSet of obstacles.
 * - For Type 1 queries: Insert obstacle `x` into our set.
 * - For Type 2 queries: Find all obstacles in the range `[0, x]`.
 *   Compute all consecutive differences between adjacent obstacles in this range, including
 *   the distance from 0 to the first obstacle, and from the last obstacle to `x`.
 *   If any of these intervals is >= sz, return true; otherwise return false.
 * This takes O(N) per type 2 query in the worst case, leading to O(Q * N) overall.
 *
 * Optimal Algorithm:
 * Use a Segment Tree combined with a TreeSet of obstacles.
 * The Segment Tree maintains the maximum interval size in the coordinate range [0, MaxX].
 * - Let `d[x]` be the distance from obstacle `x` to its predecessor obstacle.
 * - If there is no obstacle at `x`, `d[x] = 0`.
 * - The Segment Tree allows us to update `d[x]` and query the maximum value in a range [0, x].
 * - Initialize the TreeSet with obstacles at `0` and a large value `MaxX = 50000`.
 *
 * Query / Update Logic:
 * - Type 1 (obstacle at `x`):
 *   Find predecessor `prev` and successor `next` of `x` in the TreeSet.
 *   Add `x` to the TreeSet.
 *   Update Segment Tree at position `x` with value `x - prev`.
 *   Update Segment Tree at position `next` with value `next - x`.
 * - Type 2 (can we place block of size `sz` in [0, x]):
 *   Find the largest obstacle <= x, say `lastObs`.
 *   Query the prefix maximum in the Segment Tree for range `[0, lastObs]`. This gives the maximum interval
 *   to the left of `lastObs`.
 *   Also consider the trailing interval from `lastObs` to `x`, which has length `x - lastObs`.
 *   If `max(SegmentTreeQuery(0, lastObs), x - lastObs) >= sz`, return true; else return false.
 * This runs in O(Q log MaxX) time and O(MaxX) space.
 */
public class Problem3161_BlockPlacementQueries {

    // --- Brute Force Approach ---
    public List<Boolean> getResultsBruteForce(int[][] queries) {
        List<Boolean> results = new ArrayList<>();
        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0); // Boundary 0

        for (int[] query : queries) {
            int type = query[0];
            if (type == 1) {
                obstacles.add(query[1]);
            } else {
                int x = query[1];
                int sz = query[2];

                int prev = 0;
                int maxInterval = 0;
                for (int obs : obstacles) {
                    if (obs > x) break;
                    maxInterval = Math.max(maxInterval, obs - prev);
                    prev = obs;
                }
                // Check from the last obstacle in [0, x] to x
                maxInterval = Math.max(maxInterval, x - prev);

                results.add(maxInterval >= sz);
            }
        }
        return results;
    }

    // --- Optimal Approach (Segment Tree + TreeSet) ---
    static class SegmentTree {
        int[] tree;
        int n;

        SegmentTree(int n) {
            this.n = n;
            this.tree = new int[4 * n];
        }

        void update(int node, int start, int end, int idx, int val) {
            if (start == end) {
                tree[node] = val;
                return;
            }
            int mid = (start + end) / 2;
            if (idx <= mid) {
                update(2 * node, start, mid, idx, val);
            } else {
                update(2 * node + 1, mid + 1, end, idx, val);
            }
            tree[node] = Math.max(tree[2 * node], tree[2 * node + 1]);
        }

        int query(int node, int start, int end, int l, int r) {
            if (r < start || end < l) {
                return 0;
            }
            if (l <= start && end <= r) {
                return tree[node];
            }
            int mid = (start + end) / 2;
            int p1 = query(2 * node, start, mid, l, r);
            int p2 = query(2 * node + 1, mid + 1, end, l, r);
            return Math.max(p1, p2);
        }
    }

    public List<Boolean> getResultsOptimal(int[][] queries) {
        // Find max X to size our segment tree
        int maxX = 0;
        for (int[] query : queries) {
            maxX = Math.max(maxX, query[1]);
        }
        maxX = Math.max(maxX, 50005); // Safe upper bound constraint

        SegmentTree st = new SegmentTree(maxX + 1);
        TreeSet<Integer> obstacles = new TreeSet<>();
        obstacles.add(0);
        obstacles.add(maxX);

        // Initially we update the obstacle at maxX with distance maxX - 0
        st.update(1, 0, maxX, maxX, maxX);

        List<Boolean> results = new ArrayList<>();

        for (int[] query : queries) {
            int type = query[0];
            if (type == 1) {
                int x = query[1];
                Integer prev = obstacles.lower(x);
                Integer next = obstacles.higher(x);

                obstacles.add(x);

                // Update d[x] = x - prev
                st.update(1, 0, maxX, x, x - prev);
                // Update d[next] = next - x
                if (next != null) {
                    st.update(1, 0, maxX, next, next - x);
                }
            } else {
                int x = query[1];
                int sz = query[2];

                // Find largest obstacle <= x
                int lastObs = obstacles.floor(x);

                // Max interval entirely to the left of lastObs
                int maxLeft = st.query(1, 0, maxX, 0, lastObs);

                // Trailing interval from lastObs to x
                int trailing = x - lastObs;

                int maxPossible = Math.max(maxLeft, trailing);
                results.add(maxPossible >= sz);
            }
        }

        return results;
    }

    public static void main(String[] args) {
        Problem3161_BlockPlacementQueries solution = new Problem3161_BlockPlacementQueries();
        // Queries:
        // [1, 2] -> Add obstacle at 2
        // [2, 4, 2] -> Can we place block of size 2 in [0, 4]?
        // [1, 7] -> Add obstacle at 7
        // [2, 8, 4] -> Can we place block of size 4 in [0, 8]?
        int[][] queries = {
            {1, 2},
            {2, 4, 2},
            {1, 7},
            {2, 8, 4}
        };

        System.out.println("Testing Block Placement Queries:");
        System.out.println("Brute Force: " + solution.getResultsBruteForce(queries));
        System.out.println("Optimal:     " + solution.getResultsOptimal(queries));
    }
}
