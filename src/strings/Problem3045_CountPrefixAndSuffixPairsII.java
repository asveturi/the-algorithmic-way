package strings;

import java.util.*;

/**
 * LeetCode 3045: Count Prefix and Suffix Pairs II
 * Category: strings
 * Difficulty: Hard
 * 
 * Brute Force Algorithm:
 * - Use nested loops to check all pairs (i, j) with i < j.
 * - For each pair, check if words[i] is both a prefix and a suffix of words[j] using startsWith() and endsWith().
 * - Since N is up to 10^5, this approach takes O(N^2 * L) time and will result in Time Limit Exceeded (TLE).
 * 
 * Optimal Algorithm (Trie of Character Pairs with Lazy Maps):
 * - Build a Trie where each node transitions on character pairs: (prefixChar, suffixChar) mapped to a combined integer key.
 * - To prevent Out-Of-Memory (OOM) issues, use a lazily-initialized HashMap for child transitions.
 * - For each word, traverse the Trie, combining the prefix and suffix characters into `(word.charAt(i) - 'a') * 26 + (word.charAt(len - 1 - i) - 'a')`.
 * - Accumulate counts of previously inserted matching prefixes/suffixes using a `long` accumulator.
 * - Finally, increment the count at the end node of the current word.
 * - This approach runs in O(Sum of word lengths) time and easily fits within memory limits.
 */
public class Problem3045_CountPrefixAndSuffixPairsII {

    // Time Complexity: O(N^2 * L) where N is the number of words, and L is the maximum length of a word.
    // Space Complexity: O(1) auxiliary space.
    public static long countPrefixSuffixPairsBruteForce(String[] words) {
        long count = 0;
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
        Map<Integer, TrieNode> children = null;
        int count = 0;

        TrieNode get(int key) {
            if (children == null) return null;
            return children.get(key);
        }

        TrieNode putIfAbsent(int key) {
            if (children == null) {
                children = new HashMap<>(4);
            }
            TrieNode next = children.get(key);
            if (next == null) {
                next = new TrieNode();
                children.put(key, next);
            }
            return next;
        }
    }

    // Time Complexity: O(Sum of Word Lengths) which is O(N * L) where L is average word length.
    // Space Complexity: O(Sum of Word Lengths) due to Trie storage.
    public static long countPrefixSuffixPairsOptimal(String[] words) {
        TrieNode root = new TrieNode();
        long totalPairs = 0;

        for (String word : words) {
            TrieNode curr = root;
            int len = word.length();
            for (int i = 0; i < len; i++) {
                char prefixChar = word.charAt(i);
                char suffixChar = word.charAt(len - 1 - i);
                int key = (prefixChar - 'a') * 26 + (suffixChar - 'a');
                
                curr = curr.putIfAbsent(key);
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
