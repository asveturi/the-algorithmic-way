package strings;

/**
 * LeetCode 3019: Number of Changing Keys
 * Category: strings
 * Difficulty: Easy
 * 
 * Brute Force Algorithm:
 * - Convert the entire input string to lowercase to handle case-insensitivity.
 * - Convert the lowercase string into a character array.
 * - Iterate through the array and count how many times adjacent characters differ.
 * - This approach is correct but performs extra allocations and scans the string multiple times.
 * 
 * Optimal Algorithm:
 * - Traverse the string from index 1 to s.length() - 1 in a single pass.
 * - Compare the character at the current index with the character at the previous index, 
 *   converting both to lowercase on-the-fly using Character.toLowerCase().
 * - Increment the counter if they are different.
 * - Uses O(1) auxiliary space and avoids full string lowercase conversion.
 */
public class Problem3019_NumberOfChangingKeys {

    // Time Complexity: O(N) - where N is the length of string s. Lowercasing the string takes O(N) time.
    // Space Complexity: O(N) - to store the new lowercase string and character array.
    public static int countKeyChangesBruteForce(String s) {
        if (s == null || s.length() <= 1) {
            return 0;
        }
        String lowerStr = s.toLowerCase();
        int changes = 0;
        for (int i = 1; i < lowerStr.length(); i++) {
            if (lowerStr.charAt(i) != lowerStr.charAt(i - 1)) {
                changes++;
            }
        }
        return changes;
    }

    // Time Complexity: O(N) - single pass through the string.
    // Space Complexity: O(1) - no extra memory allocated.
    public static int countKeyChangesOptimal(String s) {
        if (s == null || s.length() <= 1) {
            return 0;
        }
        int changes = 0;
        for (int i = 1; i < s.length(); i++) {
            char curr = Character.toLowerCase(s.charAt(i));
            char prev = Character.toLowerCase(s.charAt(i - 1));
            if (curr != prev) {
                changes++;
            }
        }
        return changes;
    }

    public static void main(String[] args) {
        String[] testCases = {"aAbBcC", "AaAaAaaA", "bB", "c", "abc"};
        for (String test : testCases) {
            System.out.println("Input: \"" + test + "\"");
            System.out.println("Brute Force changes: " + countKeyChangesBruteForce(test));
            System.out.println("Optimal changes:     " + countKeyChangesOptimal(test));
            System.out.println();
        }
    }
}
