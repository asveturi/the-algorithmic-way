package arrays;

import java.util.*;

/**
 * LeetCode Problem 121: Best Time to Buy and Sell Stock
 * Category: Arrays
 * Difficulty: Easy
 *
 * Brute Force Algorithm:
 * Check all possible pairs of buying and selling days, where the selling day is after the buying day.
 * Calculate the profit for each pair and keep track of the maximum profit found.
 *
 * Optimal Algorithm:
 * Traverse the stock prices array once while maintaining two variables:
 * 1. The minimum price seen so far (minPrice).
 * 2. The maximum profit that can be achieved (maxProfit).
 * For each price, update minPrice if the current price is lower.
 * Otherwise, calculate the profit if we sell today (current price - minPrice)
 * and update maxProfit if it exceeds the previously recorded maxProfit.
 */
public class Problem0121_BestTimeToBuyAndSellStock {

    // Time Complexity: O(N^2) where N is the number of days.
    // Space Complexity: O(1) as no extra space is used.
    public int maxProfitBruteForce(int[] prices) {
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                int profit = prices[j] - prices[i];
                if (profit > maxProfit) {
                    maxProfit = profit;
                }
            }
        }
        return maxProfit;
    }

    // Time Complexity: O(N) where N is the number of days.
    // Space Complexity: O(1) as no extra space is used.
    public int maxProfitOptimal(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;
        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            } else {
                maxProfit = Math.max(maxProfit, price - minPrice);
            }
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        Problem0121_BestTimeToBuyAndSellStock solver = new Problem0121_BestTimeToBuyAndSellStock();
        int[] prices = {7, 1, 5, 3, 6, 4};

        System.out.println("Stock Prices: " + Arrays.toString(prices));

        int bruteResult = solver.maxProfitBruteForce(prices);
        System.out.println("Max Profit (Brute Force): " + bruteResult);

        int optimalResult = solver.maxProfitOptimal(prices);
        System.out.println("Max Profit (Optimal): " + optimalResult);
    }
}
