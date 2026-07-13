package strings;

import java.util.*;

/**
 * LeetCode 3043: Find the Length of the Longest Common Prefix
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm:
 * - Compare each number in arr1 with each number in arr2.
 * - Convert both numbers to strings and find their longest common prefix.
 * - Keep track of the maximum length.
 * - Since arr1 and arr2 can have up to 5 * 10^4 elements, this O(N * M * L) approach will TLE.
 * 
 * Optimal Algorithm (HashSet of Prefix Integers):
 * - Populate a HashSet with all possible prefixes of all numbers in arr1.
 * - For each number x, we can get its prefixes by dividing x by 10 repeatedly (e.g. 123 -> 123, 12, 1).
 * - For each number y in arr2, check its prefixes (by dividing by 10 repeatedly) against the HashSet.
 * - If a prefix is found in the HashSet, calculate its length and update the maximum length.
 * - To optimize, we can stop checking a number once its remaining digits are less than or equal to the current max length.
 */
public class Problem3043_FindLengthOfLongestCommonPrefix {

    // Time Complexity: O(N * M * L) where N = arr1.length, M = arr2.length, L is the max number of digits (at most 8).
    // Space Complexity: O(L) to store string representations.
    public static int longestCommonPrefixBruteForce(int[] arr1, int[] arr2) {
        int maxLen = 0;
        for (int val1 : arr1) {
            String s1 = String.valueOf(val1);
            for (int val2 : arr2) {
                String s2 = String.valueOf(val2);
                int common = 0;
                int minLen = Math.min(s1.length(), s2.length());
                for (int k = 0; k < minLen; k++) {
                    if (s1.charAt(k) == s2.charAt(k)) {
                        common++;
                    } else {
                        break;
                    }
                }
                maxLen = Math.max(maxLen, common);
            }
        }
        return maxLen;
    }

    // Time Complexity: O((N + M) * L) where N = arr1.length, M = arr2.length, L <= 8.
    // Space Complexity: O(N * L) to store the prefixes in the HashSet.
    public static int longestCommonPrefixOptimal(int[] arr1, int[] arr2) {
        Set<Integer> prefixes = new HashSet<>();
        for (int val : arr1) {
            while (val > 0) {
                prefixes.add(val);
                val /= 10;
            }
        }

        int maxLen = 0;
        for (int val : arr2) {
            while (val > 0) {
                // If the number of digits in val is <= maxLen, no need to check further prefixes of val
                int len = getDigitCount(val);
                if (len <= maxLen) {
                    break;
                }
                if (prefixes.contains(val)) {
                    maxLen = Math.max(maxLen, len);
                    break; // Since we check from longest prefix downwards, once we hit a match, it is the longest for this val
                }
                val /= 10;
            }
        }
        return maxLen;
    }

    private static int getDigitCount(int val) {
        if (val == 0) return 1;
        return (int) Math.log10(val) + 1;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 10, 100};
        int[] arr2 = {1000};
        
        int[] arr3 = {1, 2, 3};
        int[] arr4 = {4, 4, 4};

        System.out.println("Arr1: " + Arrays.toString(arr1) + ", Arr2: " + Arrays.toString(arr2));
        System.out.println("Brute Force: " + longestCommonPrefixBruteForce(arr1, arr2));
        System.out.println("Optimal:     " + longestCommonPrefixOptimal(arr1, arr2));
        System.out.println();

        System.out.println("Arr3: " + Arrays.toString(arr3) + ", Arr4: " + Arrays.toString(arr4));
        System.out.println("Brute Force: " + longestCommonPrefixBruteForce(arr3, arr4));
        System.out.println("Optimal:     " + longestCommonPrefixOptimal(arr3, arr4));
        System.out.println();
    }
}
