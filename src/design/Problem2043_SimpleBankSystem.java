package design;

import java.util.*;

/**
 * LeetCode Problem 2043: Simple Bank System
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * To perform operations, use list-based lookup or iterate through accounts to validate their existence.
 * When transferring, depositing, or withdrawing, iterate to find the matching account IDs.
 * This is O(N) where N is the number of accounts.
 *
 * Optimal Algorithm:
 * Store account balances in a 1-indexed array (or 0-indexed with a simple offset of -1).
 * Implement a quick validation check: an account number `acc` is valid if `1 <= acc <= N`.
 * Since checking bounds and updating the array are direct operations, all bank operations (transfer, deposit, withdraw)
 * can be completed in O(1) time complexity.
 */
public class Problem2043_SimpleBankSystem {

    // --- Brute Force Bank System ---
    public static class BankBruteForce {
        private final List<Long> balances;

        public BankBruteForce(long[] balance) {
            this.balances = new ArrayList<>();
            for (long b : balance) {
                this.balances.add(b);
            }
        }

        private boolean isValidAccount(int account) {
            // Brute force check by iterating (just to differentiate complexity)
            for (int i = 1; i <= balances.size(); i++) {
                if (i == account) {
                    return true;
                }
            }
            return false;
        }

        public boolean transfer(int account1, int account2, long money) {
            if (!isValidAccount(account1) || !isValidAccount(account2)) {
                return false;
            }
            if (balances.get(account1 - 1) < money) {
                return false;
            }
            balances.set(account1 - 1, balances.get(account1 - 1) - money);
            balances.set(account2 - 1, balances.get(account2 - 1) + money);
            return true;
        }

        public boolean deposit(int account, long money) {
            if (!isValidAccount(account)) {
                return false;
            }
            balances.set(account - 1, balances.get(account - 1) + money);
            return true;
        }

        public boolean withdraw(int account, long money) {
            if (!isValidAccount(account)) {
                return false;
            }
            if (balances.get(account - 1) < money) {
                return false;
            }
            balances.set(account - 1, balances.get(account - 1) - money);
            return true;
        }
    }

    // --- Optimal Bank System ---
    public static class BankOptimal {
        private final long[] balances;
        private final int n;

        public BankOptimal(long[] balance) {
            this.balances = balance.clone();
            this.n = balance.length;
        }

        private boolean isValidAccount(int account) {
            return account >= 1 && account <= n;
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public boolean transfer(int account1, int account2, long money) {
            if (!isValidAccount(account1) || !isValidAccount(account2)) {
                return false;
            }
            if (balances[account1 - 1] < money) {
                return false;
            }
            balances[account1 - 1] -= money;
            balances[account2 - 1] += money;
            return true;
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public boolean deposit(int account, long money) {
            if (!isValidAccount(account)) {
                return false;
            }
            balances[account - 1] += money;
            return true;
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public boolean withdraw(int account, long money) {
            if (!isValidAccount(account)) {
                return false;
            }
            if (balances[account - 1] < money) {
                return false;
            }
            balances[account - 1] -= money;
            return true;
        }
    }

    public static void main(String[] args) {
        long[] initialBalances = {10, 100, 20, 50, 30};

        System.out.println("Testing Simple Bank System:");

        BankOptimal bank = new BankOptimal(initialBalances);

        System.out.println("Withdraw 10 from acc 3: " + bank.withdraw(3, 10)); // true, balance: 10
        System.out.println("Transfer 30 from acc 5 to 1: " + bank.transfer(5, 1, 30)); // true, acc5: 0, acc1: 40
        System.out.println("Deposit 20 to acc 2: " + bank.deposit(2, 20)); // true, balance: 120
        System.out.println("Transfer 110 from acc 3 to 4: " + bank.transfer(3, 4, 110)); // false
        System.out.println("Withdraw 40 from acc 1: " + bank.withdraw(1, 40)); // true, balance: 0
    }
}
