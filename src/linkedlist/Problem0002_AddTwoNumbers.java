package linkedlist;

import java.math.BigInteger;

/**
 * LeetCode 2: Add Two Numbers
 * Category: linkedlist
 * Difficulty: Medium
 * 
 * Brute Force Algorithm (BigInteger Parsing and Reconstruction):
 * - Traverse both linked lists to extract their numeric values as BigInteger (since the values can exceed standard integer/long ranges).
 * - Perform addition of the two BigInteger values.
 * - Convert the resulting sum back to a linked list by extracting digits from the end.
 * 
 * Optimal Algorithm (Elementary Addition Simulation):
 * - Iterate through both linked lists simultaneously.
 * - Use a carry variable to keep track of values greater than or equal to 10.
 * - Create a dummy head node to simplify list building, and a current pointer to append new nodes.
 * - In each step, calculate the sum of values of the current nodes and carry. Update carry and append a new node with the value `sum % 10`.
 * - Move to the next nodes. If one list runs out, treat its node value as 0.
 * - If a carry remains after traversing both lists, append a new node with value 1.
 */
public class Problem0002_AddTwoNumbers {

    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // Time Complexity: O(N + M) where N and M are the lengths of the two lists.
    // Space Complexity: O(N + M) to reconstruct the list and store BigInteger values.
    public static ListNode addTwoNumbersBruteForce(ListNode l1, ListNode l2) {
        BigInteger num1 = getNumberFromList(l1);
        BigInteger num2 = getNumberFromList(l2);
        BigInteger sum = num1.add(num2);
        
        return getListFromNumber(sum);
    }

    private static BigInteger getNumberFromList(ListNode node) {
        StringBuilder sb = new StringBuilder();
        while (node != null) {
            sb.append(node.val);
            node = node.next;
        }
        // The list represents the number in reverse order, so we reverse it to read standard BigInteger
        return new BigInteger(sb.reverse().toString());
    }

    private static ListNode getListFromNumber(BigInteger sum) {
        String sumStr = sum.toString();
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        // The string represents the number in normal order. We read from right to left to build the reversed list.
        for (int i = sumStr.length() - 1; i >= 0; i--) {
            current.next = new ListNode(sumStr.charAt(i) - '0');
            current = current.next;
        }
        return dummy.next;
    }

    // Time Complexity: O(max(N, M)) - single pass through both lists.
    // Space Complexity: O(max(N, M)) - to construct the output list.
    public static ListNode addTwoNumbersOptimal(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;
        
        while (l1 != null || l2 != null || carry != 0) {
            int val1 = l1 != null ? l1.val : 0;
            int val2 = l2 != null ? l2.val : 0;
            int sum = val1 + val2 + carry;
            
            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;
            
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
        }
        
        return dummy.next;
    }

    public static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) {
                System.out.print(" -> ");
            }
            curr = curr.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        // Setup inputs: 2 -> 4 -> 3 (342) and 5 -> 6 -> 4 (465)
        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        System.out.print("List 1: ");
        printList(l1);
        System.out.print("List 2: ");
        printList(l2);

        System.out.print("Brute Force Result: ");
        ListNode resBF = addTwoNumbersBruteForce(l1, l2);
        printList(resBF);

        System.out.print("Optimal Result:     ");
        ListNode resOpt = addTwoNumbersOptimal(l1, l2);
        printList(resOpt);
        System.out.println();

        // Setup inputs: 9 -> 9 -> 9 and 1
        ListNode l3 = new ListNode(9, new ListNode(9, new ListNode(9)));
        ListNode l4 = new ListNode(1);

        System.out.print("List 3: ");
        printList(l3);
        System.out.print("List 4: ");
        printList(l4);

        System.out.print("Brute Force Result: ");
        ListNode resBF2 = addTwoNumbersBruteForce(l3, l4);
        printList(resBF2);

        System.out.print("Optimal Result:     ");
        ListNode resOpt2 = addTwoNumbersOptimal(l3, l4);
        printList(resOpt2);
    }
}
