package strings;

import java.util.*;

/**
 * LeetCode 3: Longest Substring Without Repeating Characters
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm:
 * - Generate all possible substrings of the input string.
 * - For each substring, check if it contains all unique characters using a Set.
 * - Update the maximum length of unique substrings found.
 * 
 * Optimal Algorithm:
 * - Use a sliding window approach with two pointers (left and right).
 * - Maintain a hash map/array to store the last seen index of each character.
 * - As the right pointer moves, if the character has been seen before and its last index is inside the current window,
 *   slide the left pointer to the right of its last seen index.
 * - Keep track of the maximum window size.
 */
public class Problem0003_LongestSubstringWithoutRepeatingCharacters {

    // Time Complexity: O(N^3) - generating all substrings takes O(N^2), and checking uniqueness takes O(N)
    // Space Complexity: O(min(N, M)) where M is the size of the character set, to store characters in the Set.
    public static int lengthOfLongestSubstringBruteForce(String s) {
        int n = s.length();
        int maxLength = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                if (allUnique(s, i, j)) {
                    maxLength = Math.max(maxLength, j - i);
                }
            }
        }
        return maxLength;
    }

    private static boolean allUnique(String s, int start, int end) {
        Set<Character> set = new HashSet<>();
        for (int i = start; i < end; i++) {
            char ch = s.charAt(i);
            if (set.contains(ch)) {
                return false;
            }
            set.add(ch);
        }
        return true;
    }

    // Time Complexity: O(N) - single pass with left and right pointers
    // Space Complexity: O(min(N, M)) where M is the size of the alphabet (e.g., 128 for ASCII or up to N for Map)
    public static int lengthOfLongestSubstringOptimal(String s) {
        int n = s.length();
        int maxLength = 0;
        // Map to store character and its index
        Map<Character, Integer> map = new HashMap<>();
        for (int right = 0, left = 0; right < n; right++) {
            char rChar = s.charAt(right);
            if (map.containsKey(rChar)) {
                left = Math.max(left, map.get(rChar) + 1);
            }
            map.put(rChar, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        String[] testInputs = {"abcabcbb", "bbbbb", "pwwkew", "", "abcdef"};
        for (String input : testInputs) {
            System.out.println("Input: \"" + input + "\"");
            System.out.println("Brute Force: " + lengthOfLongestSubstringBruteForce(input));
            System.out.println("Optimal: " + lengthOfLongestSubstringOptimal(input));
            System.out.println();
        }
    }
}
