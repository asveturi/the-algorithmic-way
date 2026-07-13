package math;

import java.util.*;

/**
 * LeetCode Problem 412: Fizz Buzz
 * Category: Math
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Iterate from 1 to n. For each number, check if it is divisible by 3 and 5 using the modulo operator.
 * If yes, append "FizzBuzz". If only divisible by 3, append "Fizz". If only by 5, append "Buzz".
 * Otherwise, append the number as a string. This uses multiple modulo operations per number.
 *
 * Optimal Algorithm:
 * We can optimize the branching and extensibility by using string concatenation or a hash map mapping
 * the divisor to the word (e.g., 3 -> "Fizz", 5 -> "Buzz"). This is clean, extensible, and avoids
 * multiple complex modulo expressions. Additionally, we can keep track of separate counters for 3 and 5 to
 * avoid modulo operations entirely, or use simple checks with string builder.
 */
public class Problem0412_FizzBuzz {

    /**
     * Brute Force approach: Direct modulo check for all conditions.
     * Time Complexity: O(N) - where N is the input integer.
     * Space Complexity: O(1) - neglecting output list storage.
     */
    public List<String> fizzBuzzBruteForce(int n) {
        List<String> result = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            boolean divisibleBy3 = (i % 3 == 0);
            boolean divisibleBy5 = (i % 5 == 0);

            if (divisibleBy3 && divisibleBy5) {
                result.add("FizzBuzz");
            } else if (divisibleBy3) {
                result.add("Fizz");
            } else if (divisibleBy5) {
                result.add("Buzz");
            } else {
                result.add(String.valueOf(i));
            }
        }
        return result;
    }

    /**
     * Optimal approach: Extensible mapping or conditional concatenation using counters.
     * Keeps two counters (fizzCount and buzzCount) to avoid the division/modulo operator.
     * Time Complexity: O(N)
     * Space Complexity: O(1) - neglecting output list storage.
     */
    public List<String> fizzBuzzOptimal(int n) {
        List<String> result = new ArrayList<>();
        int fizz = 0;
        int buzz = 0;
        for (int i = 1; i <= n; i++) {
            fizz++;
            buzz++;

            if (fizz == 3 && buzz == 5) {
                result.add("FizzBuzz");
                fizz = 0;
                buzz = 0;
            } else if (fizz == 3) {
                result.add("Fizz");
                fizz = 0;
            } else if (buzz == 5) {
                result.add("Buzz");
                buzz = 0;
            } else {
                result.add(Integer.toString(i));
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Problem0412_FizzBuzz solution = new Problem0412_FizzBuzz();
        int n = 15;
        System.out.println("Testing Fizz Buzz for n = " + n);
        System.out.println("Brute Force: " + solution.fizzBuzzBruteForce(n));
        System.out.println("Optimal:     " + solution.fizzBuzzOptimal(n));
    }
}
