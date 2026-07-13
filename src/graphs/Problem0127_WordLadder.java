package graphs;

import java.util.*;

/**
 * LeetCode 127: Word Ladder
 * Category: Graphs
 * Difficulty: Hard
 *
 * Brute Force Algorithm:
 * A standard Breadth-First Search (BFS) starting from the beginWord. At each step, to find the neighbors of the current
 * word, we iterate through the entire word list and check if the word differs by exactly one character and has not been
 * visited.
 *
 * Optimal Algorithm:
 * Bidirectional BFS. We run two simultaneous Breadth-First Searches, one starting from the beginWord and the other from
 * the endWord. In each step, we expand the search frontier that has fewer elements. For neighbor generation, we mutate
 * each character of the current word from 'a' to 'z' and check if the mutated word exists in our word set, which is
 * much faster than checking the entire list linearly when the word list is large.
 */
public class Problem0127_WordLadder {

    /**
     * Brute Force Approach: Standard BFS with O(N) neighbor check.
     * Time Complexity: O(N^2 * L) where N is the number of words in the wordList and L is the length of each word.
     * Space Complexity: O(N * L) to store the visited set and BFS queue.
     */
    public int ladderLengthBruteForce(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(beginWord);
        visited.add(beginWord);
        int level = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                String curr = queue.poll();
                if (curr.equals(endWord)) {
                    return level;
                }

                // Brute force neighbor search: scan all words in the list
                for (String word : wordList) {
                    if (!visited.contains(word) && isNeighbor(curr, word)) {
                        visited.add(word);
                        queue.offer(word);
                    }
                }
            }
            level++;
        }

        return 0;
    }

    private boolean isNeighbor(String a, String b) {
        if (a.length() != b.length()) return false;
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
                if (diff > 1) return false;
            }
        }
        return diff == 1;
    }

    /**
     * Optimal Approach: Bidirectional BFS with Character Mutation.
     * Time Complexity: O(N * L^2) where N is the number of words in the list and L is the length of a word.
     *                  For each word, we mutate L positions with 26 letters, and String creation/lookup takes O(L).
     * Space Complexity: O(N * L) to store the word sets.
     */
    public int ladderLengthOptimal(String beginWord, String endWord, List<String> wordList) {
        Set<String> wordSet = new HashSet<>(wordList);
        if (!wordSet.contains(endWord)) {
            return 0;
        }

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        Set<String> visited = new HashSet<>();

        beginSet.add(beginWord);
        endSet.add(endWord);
        int level = 1;

        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            // Always expand the smaller set to minimize search space
            if (beginSet.size() > endSet.size()) {
                Set<String> temp = beginSet;
                beginSet = endSet;
                endSet = temp;
            }

            Set<String> nextSet = new HashSet<>();
            for (String word : beginSet) {
                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char originalChar = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == originalChar) continue;
                        chars[i] = c;
                        String target = String.valueOf(chars);

                        if (endSet.contains(target)) {
                            return level + 1;
                        }

                        if (wordSet.contains(target) && !visited.contains(target)) {
                            visited.add(target);
                            nextSet.add(target);
                        }
                    }
                    chars[i] = originalChar;
                }
            }
            beginSet = nextSet;
            level++;
        }

        return 0;
    }

    public static void main(String[] args) {
        Problem0127_WordLadder solver = new Problem0127_WordLadder();

        String beginWord = "hit";
        String endWord = "cog";
        List<String> wordList = new ArrayList<>(Arrays.asList("hot", "dot", "dog", "lot", "log", "cog"));

        System.out.println("Word Ladder Test Case:");
        System.out.println("Begin Word: " + beginWord);
        System.out.println("End Word: " + endWord);
        System.out.println("Word List: " + wordList);

        int bruteForceResult = solver.ladderLengthBruteForce(beginWord, endWord, wordList);
        System.out.println("Brute Force Result: " + bruteForceResult);

        int optimalResult = solver.ladderLengthOptimal(beginWord, endWord, wordList);
        System.out.println("Optimal Result: " + optimalResult);
    }
}
