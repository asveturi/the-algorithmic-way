package advanced;

import java.util.*;

/**
 * LeetCode Problem 2141: Maximum Running Time of N Computers
 * Category: Advanced
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * Try every possible target time `t` sequentially starting from 1.
 * For each time `t`, check if the sum of contributions of all batteries is sufficient to run `n` computers
 * for `t` minutes. The contribution of a battery with charge `c` is min(c, t).
 * Thus, we check if `sum(min(c, t)) >= n * t`.
 * We stop and return `t - 1` when the condition is first violated.
 * Since the sum of battery charges can be up to 10^14, this approach is extremely slow and will result in TLE.
 *
 * Optimal Algorithm:
 * Use binary search on the answer (the running time `t`).
 * The search space for the running time is between `0` and `sum(batteries) / n`.
 * For a guess `mid`, we check if it is feasible in O(M) time where M is the number of batteries:
 *   Feasibility condition: `sum(min(battery_charge, mid)) >= n * mid`.
 * If it is feasible, we try a larger time (search in the right half); otherwise, we try a smaller time
 * (search in the left half).
 * The time complexity becomes O(M * log(sum(batteries)/n)).
 */
public class Problem2141_MaximumRunningTimeOfNComputers {

    /**
     * Brute Force approach: Linear search for the maximum time.
     * Time Complexity: O(T * M) - where T is the maximum running time and M is batteries.length.
     * Space Complexity: O(1)
     */
    public long maxRunTimeBruteForce(int n, int[] batteries) {
        long sum = 0;
        for (int b : batteries) {
            sum += b;
        }

        long t = 1;
        while (true) {
            long totalContribution = 0;
            for (int b : batteries) {
                totalContribution += Math.min(b, t);
            }
            if (totalContribution < n * t) {
                return t - 1;
            }
            t++;
        }
    }

    /**
     * Optimal approach: Binary Search on the target running time.
     * Time Complexity: O(M * log(S)) - where M is batteries.length and S is sum(batteries).
     * Space Complexity: O(1)
     */
    public long maxRunTimeOptimal(int n, int[] batteries) {
        long sum = 0;
        for (int b : batteries) {
            sum += b;
        }

        long low = 0;
        long high = sum / n;
        long ans = 0;

        while (low <= high) {
            long mid = low + (high - low) / 2;
            if (isPossible(n, batteries, mid)) {
                ans = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return ans;
    }

    private boolean isPossible(int n, int[] batteries, long target) {
        long totalPower = 0;
        for (int b : batteries) {
            totalPower += Math.min(b, target);
            if (totalPower >= n * target) {
                return true;
            }
        }
        return totalPower >= n * target;
    }

    public static void main(String[] args) {
        Problem2141_MaximumRunningTimeOfNComputers solution = new Problem2141_MaximumRunningTimeOfNComputers();
        int n = 2;
        int[] batteries = {3, 3, 3};

        System.out.println("Testing Maximum Running Time of N Computers:");
        System.out.println("Input: n = " + n + ", batteries = " + Arrays.toString(batteries));
        System.out.println("  Brute Force: " + solution.maxRunTimeBruteForce(n, batteries));
        System.out.println("  Optimal:     " + solution.maxRunTimeOptimal(n, batteries));
    }
}
