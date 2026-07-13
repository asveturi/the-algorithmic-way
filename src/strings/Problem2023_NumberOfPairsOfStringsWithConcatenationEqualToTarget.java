package strings;

import java.util.*;

/**
 * LeetCode 2023: Number of Pairs of Strings With Concatenation Equal to Target
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm:
 * - Use nested loops to generate every pair of indices (i, j) where i != j.
 * - Concatenate nums[i] and nums[j], then check if the concatenated string is equal to target.
 * - Count the number of matches.
 * 
 * Optimal Algorithm (Frequency Map with Target Splits):
 * - Populate a hash map containing the frequency of each string in `nums`.
 * - Iterate through every possible split point of the target string.
 * - Split target into two parts: prefix (from 0 to k) and suffix (from k to target.length()).
 * - Check if both prefix and suffix exist in our frequency map.
 * - If prefix and suffix are identical, the number of combinations is count * (count - 1).
 * - If they are different, the number of combinations is count(prefix) * count(suffix).
 * - Sum these combinations up for the final result.
 */
public class Problem2023_NumberOfPairsOfStringsWithConcatenationEqualToTarget {

    // Time Complexity: O(N^2 * L) where N is the number of elements in nums, and L is the length of target.
    // Space Complexity: O(L) - to store the concatenated string.
    public static int numOfPairsBruteForce(String[] nums, String target) {
        int count = 0;
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    if ((nums[i] + nums[j]).equals(target)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    // Time Complexity: O(N * K + L^2) where N is the size of nums, K is the average length of strings in nums, 
    //                  and L is the length of target.
    // Space Complexity: O(N * K) - to store elements in the frequency map.
    public static int numOfPairsOptimal(String[] nums, String target) {
        Map<String, Integer> freqMap = new HashMap<>();
        for (String num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int count = 0;
        int targetLen = target.length();

        // Split target into prefix and suffix
        for (int i = 1; i < targetLen; i++) {
            String prefix = target.substring(0, i);
            String suffix = target.substring(i);

            if (freqMap.containsKey(prefix) && freqMap.containsKey(suffix)) {
                if (prefix.equals(suffix)) {
                    int freq = freqMap.get(prefix);
                    count += freq * (freq - 1);
                } else {
                    count += freqMap.get(prefix) * freqMap.get(suffix);
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        String[][] testNums = {
            {"777", "7", "77", "77"},
            {"123", "4", "12", "34"},
            {"1", "1", "1"}
        };
        String[] testTargets = {"7777", "1234", "11"};

        for (int i = 0; i < testNums.length; i++) {
            System.out.println("Nums: " + Arrays.toString(testNums[i]) + ", Target: \"" + testTargets[i] + "\"");
            System.out.println("Brute Force count: " + numOfPairsBruteForce(testNums[i], testTargets[i]));
            System.out.println("Optimal count: " + numOfPairsOptimal(testNums[i], testTargets[i]));
            System.out.println();
        }
    }
}
