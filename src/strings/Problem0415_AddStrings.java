package strings;

import java.math.BigInteger;

/**
 * LeetCode 415: Add Strings
 * Category: strings
 * Difficulty: Easy
 * 
 * Brute Force Algorithm:
 * - Use Java's BigInteger class to parse the strings directly into arbitrarily large numbers.
 * - Perform addition and then convert the result back to a string.
 * - Although simple, this relies on built-in library features and incurs high parsing overhead.
 * 
 * Optimal Algorithm (Elementary Math Column Addition):
 * - Use two pointers starting at the end of both strings (least significant digits).
 * - Keep track of a carry variable.
 * - Loop while there are digits left in either string or a non-zero carry remains.
 * - Add the digits and carry, append the digit part to a StringBuilder, and update the carry.
 * - Reverse the StringBuilder at the end to get the final answer.
 */
public class Problem0415_AddStrings {

    // Time Complexity: O(N + M) - parsing and adding large numbers using BigInteger.
    // Space Complexity: O(N + M) - to store the parsed numbers and result.
    public static String addStringsBruteForce(String num1, String num2) {
        BigInteger n1 = new BigInteger(num1);
        BigInteger n2 = new BigInteger(num2);
        return n1.add(n2).toString();
    }

    // Time Complexity: O(max(N, M)) - single pass over the length of the longer string.
    // Space Complexity: O(max(N, M)) - to store the resulting character sequence in the StringBuilder.
    public static String addStringsOptimal(String num1, String num2) {
        StringBuilder sb = new StringBuilder();
        int i = num1.length() - 1;
        int j = num2.length() - 1;
        int carry = 0;
        
        while (i >= 0 || j >= 0 || carry > 0) {
            int digit1 = i >= 0 ? num1.charAt(i) - '0' : 0;
            int digit2 = j >= 0 ? num2.charAt(j) - '0' : 0;
            int sum = digit1 + digit2 + carry;
            
            sb.append(sum % 10);
            carry = sum / 10;
            
            i--;
            j--;
        }
        
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        String[][] testCases = {
            {"11", "123"},
            {"456", "77"},
            {"0", "0"},
            {"999999999999999999", "1"}
        };
        for (String[] test : testCases) {
            System.out.println("Num 1: \"" + test[0] + "\", Num 2: \"" + test[1] + "\"");
            System.out.println("Brute Force (BigInteger): " + addStringsBruteForce(test[0], test[1]));
            System.out.println("Optimal (Column Addition): " + addStringsOptimal(test[0], test[1]));
            System.out.println();
        }
    }
}
