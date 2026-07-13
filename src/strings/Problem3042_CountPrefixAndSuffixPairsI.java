package strings;

import java.util.*;

/**
 * LeetCode 3042: Count Prefix and Suffix Pairs I
 * Category: strings
 * Difficulty: Easy
 * 
 * Brute Force Algorithm:
 * - Use nested loops to check all pairs (i, j) with i < j.
 * - For each pair, check if words[i] is both a prefix and a suffix of words[j].
 * - This can be done using startsWith() and endsWith() methods in Java.
 * 
 * Optimal Algorithm (Trie of Character Pairs):
 * - Define a Trie where each transition is based on a pair of characters: (words[j].charAt(k), words[j].charAt(len - 1 - k)).
 * - For each word in words, traverse/insert it into the Trie.
 * - At each step k of traversing word words[j], check if any previous word ended at the current Trie node.
 * - If yes, add the frequency of words ending at that node to our count.
 * - Finally, increment the count of words ending at the leaf node of words[j].
 * - This scales linearly with the total number of characters across all words, which is O(sum of word lengths).
 */
public class Problem3042_CountPrefixAndSuffixPairsI {

    // Time Complexity: O(N^2 * L) where N is the number of words, and L is the maximum length of a word.
    // Space Complexity: O(1) auxiliary space.
    public static int countPrefixSuffixPairsBruteForce(String[] words) {
        int count = 0;
        int n = words.length;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (isPrefixAndSuffix(words[i], words[j])) {
                    count++;
                }
            }
        }
        return count;
    }

    private static boolean isPrefixAndSuffix(String str1, String str2) {
        return str2.startsWith(str1) && str2.endsWith(str1);
    }

    private static class TrieNode {
        // Since characters are lowercase English letters, a pair (c1, c2) can be mapped to (c1 - 'a') * 26 + (c2 - 'a')
        // The number of possible pairs is 26 * 26 = 676.
        TrieNode[] children = new TrieNode[676];
        int count = 0;
    }

    // Time Complexity: O(N * L) where N is the number of words, and L is the maximum length of a word.
    // Space Complexity: O(N * L) to store the Trie structure.
    public static int countPrefixSuffixPairsOptimal(String[] words) {
        TrieNode root = new TrieNode();
        int totalPairs = 0;

        for (String word : words) {
            TrieNode curr = root;
            int len = word.length();
            for (int i = 0; i < len; i++) {
                char prefixChar = word.charAt(i);
                char suffixChar = word.charAt(len - 1 - i);
                int key = (prefixChar - 'a') * 26 + (suffixChar - 'a');
                
                if (curr.children[key] == null) {
                    curr.children[key] = new TrieNode();
                }
                curr = curr.children[key];
                // Accumulate counts of previously inserted words that ended here
                totalPairs += curr.count;
            }
            curr.count++;
        }

        return totalPairs;
    }

    public static void main(String[] args) {
        String[][] testCases = {
            {"a", "aba", "ababa", "aa"},
            {"pa", "papa", "ma", "mama"},
            {"abab", "ab"}
        };

        for (String[] test : testCases) {
            System.out.println("Words: " + Arrays.toString(test));
            System.out.println("Brute Force: " + countPrefixSuffixPairsBruteForce(test));
            System.out.println("Optimal:     " + countPrefixSuffixPairsOptimal(test));
            System.out.println();
        }
    }
}
