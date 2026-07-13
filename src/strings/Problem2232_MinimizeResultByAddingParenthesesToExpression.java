package strings;

/**
 * LeetCode 2232: Minimize Result by Adding Parentheses to Expression
 * Category: strings
 * Difficulty: Medium
 * 
 * Brute Force Algorithm (Generate and Evaluate via String Parsing):
 * - Generate all possible strings by inserting '(' at all possible positions in the left operand 
 *   and ')' at all possible positions in the right operand.
 * - Evaluate each string using a general expression parser (e.g. tracking parenthesis and operators).
 * - Keep track of the string that yields the minimum result.
 * 
 * Optimal Algorithm (Direct Indexing and Math Evaluation):
 * - Split the expression into two parts around the '+' sign: leftPart and rightPart.
 * - Loop through all possible split positions for leftPart (index i) and rightPart (index j).
 * - Split leftPart into a multiplier `a` (from 0 to i) and an addend `b` (from i to end).
 * - Split rightPart into an addend `c` (from 0 to j) and a multiplier `d` (from j to end).
 * - Convert these parts directly to integers (if `a` or `d` is empty, treat its value as 1).
 * - Evaluate the value mathematically: `val = a_val * (b_val + c_val) * d_val`.
 * - Find the minimum value and format the corresponding string.
 */
public class Problem2232_MinimizeResultByAddingParenthesesToExpression {

    // Time Complexity: O(N^3) where N is expression length (due to string generation and parsing/evaluation).
    // Space Complexity: O(N) - to store intermediate strings.
    public static String minimizeResultBruteForce(String expression) {
        String[] parts = expression.split("\\+");
        String left = parts[0];
        String right = parts[1];
        
        int minValue = Integer.MAX_VALUE;
        String bestExpr = "";
        
        for (int i = 0; i < left.length(); i++) {
            for (int j = 1; j <= right.length(); j++) {
                String candidate = left.substring(0, i) + "(" + left.substring(i) + "+" 
                                 + right.substring(0, j) + ")" + right.substring(j);
                int val = evaluateStringExpression(candidate);
                if (val < minValue) {
                    minValue = val;
                    bestExpr = candidate;
                }
            }
        }
        return bestExpr;
    }

    private static int evaluateStringExpression(String expr) {
        // Find indices of '(', '+', and ')'
        int openParen = expr.indexOf('(');
        int plus = expr.indexOf('+');
        int closeParen = expr.indexOf(')');
        
        String aStr = expr.substring(0, openParen);
        String bStr = expr.substring(openParen + 1, plus);
        String cStr = expr.substring(plus + 1, closeParen);
        String dStr = expr.substring(closeParen + 1);
        
        int a = aStr.isEmpty() ? 1 : Integer.parseInt(aStr);
        int b = Integer.parseInt(bStr);
        int c = Integer.parseInt(cStr);
        int d = dStr.isEmpty() ? 1 : Integer.parseInt(dStr);
        
        return a * (b + c) * d;
    }

    // Time Complexity: O(N^2) where N is the length of expression.
    // Space Complexity: O(N) - to construct the final best string.
    public static String minimizeResultOptimal(String expression) {
        int plusIdx = expression.indexOf('+');
        String left = expression.substring(0, plusIdx);
        String right = expression.substring(plusIdx + 1);
        
        int minValue = Integer.MAX_VALUE;
        String result = "";
        
        for (int i = 0; i < left.length(); i++) {
            String aStr = left.substring(0, i);
            String bStr = left.substring(i);
            int aVal = aStr.isEmpty() ? 1 : Integer.parseInt(aStr);
            int bVal = Integer.parseInt(bStr);
            
            for (int j = 1; j <= right.length(); j++) {
                String cStr = right.substring(0, j);
                String dStr = right.substring(j);
                int cVal = Integer.parseInt(cStr);
                int dVal = dStr.isEmpty() ? 1 : Integer.parseInt(dStr);
                
                int currentResult = aVal * (bVal + cVal) * dVal;
                if (currentResult < minValue) {
                    minValue = currentResult;
                    result = aStr + "(" + bStr + "+" + cStr + ")" + dStr;
                }
            }
        }
        
        return result;
    }

    public static void main(String[] args) {
        String[] testCases = {"247+38", "12+34", "999+999"};
        for (String test : testCases) {
            System.out.println("Expression: \"" + test + "\"");
            System.out.println("Brute Force: \"" + minimizeResultBruteForce(test) + "\"");
            System.out.println("Optimal:     \"" + minimizeResultOptimal(test) + "\"");
            System.out.println();
        }
    }
}
