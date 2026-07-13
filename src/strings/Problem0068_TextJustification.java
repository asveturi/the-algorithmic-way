package strings;

import java.util.*;

/**
 * LeetCode 68: Text Justification
 * Category: strings
 * Difficulty: Hard
 * 
 * Brute Force Algorithm (Simulated Line-by-Line Construction):
 * - Iterate through words and group them into lines such that the total length of words 
 *   plus minimum single spaces between them does not exceed maxWidth.
 * - For each line, compute how many spaces are needed.
 * - Distribute spaces as evenly as possible. If the number of spaces does not divide evenly, 
 *   assign extra spaces to the left slots.
 * - Hand-craft special logic for single-word lines and the last line (left-justified).
 * 
 * Optimal Algorithm (Clean O(N) Greedy Pointer Simulation):
 * - Track the range of words for the current line using two pointers (i and j).
 * - Avoid intermediate list copies of words; work directly with indices.
 * - Calculate spacing using math: total spaces = `maxWidth - sumOfWordLengths`.
 * - If it's the last line or a single-word line, left-justify (single space between words, pad the rest on the right).
 * - Otherwise, distribute spaces evenly: `baseSpaces = spaces / (numberOfGaps)` and `extraSpaces = spaces % (numberOfGaps)`.
 * - Use a StringBuilder to construct each line in O(N) total time.
 */
public class Problem0068_TextJustification {

    // Time Complexity: O(N) - where N is the total number of characters in words.
    // Space Complexity: O(N) - to store intermediate line representation.
    public static List<String> fullJustifyBruteForce(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            List<String> currentLineWords = new ArrayList<>();
            int currentLength = 0;
            while (i < words.length && currentLength + words[i].length() + currentLineWords.size() <= maxWidth) {
                currentLength += words[i].length();
                currentLineWords.add(words[i]);
                i++;
            }
            
            StringBuilder line = new StringBuilder();
            boolean isLastLine = (i == words.length);
            int gaps = currentLineWords.size() - 1;
            
            if (isLastLine || gaps == 0) {
                // Left justified
                for (int k = 0; k < currentLineWords.size(); k++) {
                    line.append(currentLineWords.get(k));
                    if (k < gaps) {
                        line.append(" ");
                    }
                }
                while (line.length() < maxWidth) {
                    line.append(" ");
                }
            } else {
                // Fully justified
                int totalSpaces = maxWidth - currentLength;
                int baseSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;
                
                for (int k = 0; k < currentLineWords.size(); k++) {
                    line.append(currentLineWords.get(k));
                    if (k < gaps) {
                        int spacesToApply = baseSpaces + (k < extraSpaces ? 1 : 0);
                        for (int s = 0; s < spacesToApply; s++) {
                            line.append(" ");
                        }
                    }
                }
            }
            result.add(line.toString());
        }
        return result;
    }

    // Time Complexity: O(N) - single pass over the words with efficient index math and no intermediate lists.
    // Space Complexity: O(1) - aux space (excluding output list).
    public static List<String> fullJustifyOptimal(String[] words, int maxWidth) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = words.length;
        
        while (i < n) {
            int j = i + 1;
            int lineLen = words[i].length();
            
            while (j < n && lineLen + words[j].length() + (j - i) <= maxWidth) {
                lineLen += words[j].length();
                j++;
            }
            
            StringBuilder sb = new StringBuilder();
            int diff = j - i - 1; // Number of gaps
            
            // If it's the last line or has only one word, left justify
            if (j == n || diff == 0) {
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        sb.append(" ");
                    }
                }
                while (sb.length() < maxWidth) {
                    sb.append(" ");
                }
            } else {
                // Middle lines, fully justify
                int spaces = (maxWidth - lineLen) / diff;
                int r = (maxWidth - lineLen) % diff;
                for (int k = i; k < j; k++) {
                    sb.append(words[k]);
                    if (k < j - 1) {
                        int currentSpaces = spaces + ((k - i) < r ? 1 : 0);
                        for (int s = 0; s < currentSpaces; s++) {
                            sb.append(" ");
                        }
                    }
                }
            }
            result.add(sb.toString());
            i = j; // Move to next line
        }
        return result;
    }

    public static void main(String[] args) {
        String[] words1 = {"This", "is", "an", "example", "of", "text", "justification."};
        int maxWidth1 = 16;
        
        String[] words2 = {"What", "must", "be", "acknowledgment", "shall", "be"};
        int maxWidth2 = 16;

        String[] words3 = {
            "Science", "is", "what", "we", "understand", "well", "enough", "to", "explain",
            "to", "a", "computer,", "art", "is", "everything", "else", "we", "do"
        };
        int maxWidth3 = 20;

        System.out.println("--- Test 1 ---");
        System.out.println("Brute Force:");
        fullJustifyBruteForce(words1, maxWidth1).forEach(s -> System.out.println("\"" + s + "\""));
        System.out.println("Optimal:");
        fullJustifyOptimal(words1, maxWidth1).forEach(s -> System.out.println("\"" + s + "\""));
        
        System.out.println("\n--- Test 2 ---");
        System.out.println("Brute Force:");
        fullJustifyBruteForce(words2, maxWidth2).forEach(s -> System.out.println("\"" + s + "\""));
        System.out.println("Optimal:");
        fullJustifyOptimal(words2, maxWidth2).forEach(s -> System.out.println("\"" + s + "\""));

        System.out.println("\n--- Test 3 ---");
        System.out.println("Brute Force:");
        fullJustifyBruteForce(words3, maxWidth3).forEach(s -> System.out.println("\"" + s + "\""));
        System.out.println("Optimal:");
        fullJustifyOptimal(words3, maxWidth3).forEach(s -> System.out.println("\"" + s + "\""));
    }
}
