package design;

import java.util.*;

/**
 * LeetCode Problem 146: LRU Cache
 * Category: Design
 * Difficulty: Medium
 *
 * Brute Force Algorithm:
 * Use a simple list (like ArrayList) of entry objects containing key, value, and access sequence/timestamp.
 * For get(key), iterate through the list to find the key. If found, update its access sequence and return value.
 * For put(key, value), if key exists, update its value and access sequence. If key does not exist, check capacity.
 * If capacity is full, iterate through the list to find the entry with the oldest access sequence, remove it,
 * and then append the new entry.
 * This results in O(N) time complexity for both get and put operations.
 *
 * Optimal Algorithm:
 * Combine a Hash Map with a Doubly Linked List.
 * The Hash Map allows O(1) lookup of keys to their corresponding nodes in the doubly linked list.
 * The Doubly Linked List allows O(1) addition of new elements (at the tail) and O(1) removal of elements
 * (either from the head if cache is full, or from the middle when an element is accessed and moved to the tail).
 * Using dummy head and tail nodes helps avoid edge case checks for null pointers.
 */
public class Problem0146_LRUCache {

    // Helper classes for Brute Force
    static class BruteForceEntry {
        int key;
        int value;
        long lastAccessed;

        BruteForceEntry(int key, int value, long lastAccessed) {
            this.key = key;
            this.value = value;
            this.lastAccessed = lastAccessed;
        }
    }

    public static class LRUCacheBruteForce {
        private final int capacity;
        private final List<BruteForceEntry> cache;
        private long counter;

        public LRUCacheBruteForce(int capacity) {
            this.capacity = capacity;
            this.cache = new ArrayList<>();
            this.counter = 0;
        }

        /**
         * Time Complexity: O(N) - where N is the number of elements in the cache.
         * Space Complexity: O(1) - scanning in-place.
         */
        public int get(int key) {
            for (BruteForceEntry entry : cache) {
                if (entry.key == key) {
                    entry.lastAccessed = ++counter;
                    return entry.value;
                }
            }
            return -1;
        }

        /**
         * Time Complexity: O(N) - where N is the number of elements in the cache.
         * Space Complexity: O(1) - scanning in-place.
         */
        public void put(int key, int value) {
            for (BruteForceEntry entry : cache) {
                if (entry.key == key) {
                    entry.value = value;
                    entry.lastAccessed = ++counter;
                    return;
                }
            }

            if (cache.size() >= capacity) {
                // Evict LRU
                int lruIndex = 0;
                long minTime = Long.MAX_VALUE;
                for (int i = 0; i < cache.size(); i++) {
                    if (cache.get(i).lastAccessed < minTime) {
                        minTime = cache.get(i).lastAccessed;
                        lruIndex = i;
                    }
                }
                cache.remove(lruIndex);
            }

            cache.add(new BruteForceEntry(key, value, ++counter));
        }
    }

    // Helper classes for Optimal
    static class Node {
        int key;
        int val;
        Node prev;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    public static class LRUCacheOptimal {
        private final int capacity;
        private final Map<Integer, Node> map;
        private final Node head;
        private final Node tail;

        public LRUCacheOptimal(int capacity) {
            this.capacity = capacity;
            this.map = new HashMap<>();
            this.head = new Node(-1, -1);
            this.tail = new Node(-1, -1);
            head.next = tail;
            tail.prev = head;
        }

        private void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
        }

        private void addToTail(Node node) {
            node.prev = tail.prev;
            node.next = tail;
            tail.prev.next = node;
            tail.prev = node;
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public int get(int key) {
            if (!map.containsKey(key)) {
                return -1;
            }
            Node node = map.get(key);
            remove(node);
            addToTail(node);
            return node.val;
        }

        /**
         * Time Complexity: O(1)
         * Space Complexity: O(1)
         */
        public void put(int key, int value) {
            if (map.containsKey(key)) {
                Node node = map.get(key);
                node.val = value;
                remove(node);
                addToTail(node);
            } else {
                if (map.size() >= capacity) {
                    Node lru = head.next;
                    remove(lru);
                    map.remove(lru.key);
                }
                Node newNode = new Node(key, value);
                map.put(key, newNode);
                addToTail(newNode);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Testing LRU Cache (Brute Force vs Optimal):");

        // Brute Force Test
        LRUCacheBruteForce lruBF = new LRUCacheBruteForce(2);
        lruBF.put(1, 1);
        lruBF.put(2, 2);
        System.out.println("BF get(1): " + lruBF.get(1)); // returns 1
        lruBF.put(3, 3); // evicts key 2
        System.out.println("BF get(2): " + lruBF.get(2)); // returns -1 (not found)
        lruBF.put(4, 4); // evicts key 1
        System.out.println("BF get(1): " + lruBF.get(1)); // returns -1 (not found)
        System.out.println("BF get(3): " + lruBF.get(3)); // returns 3
        System.out.println("BF get(4): " + lruBF.get(4)); // returns 4

        System.out.println("-------------------------");

        // Optimal Test
        LRUCacheOptimal lruOpt = new LRUCacheOptimal(2);
        lruOpt.put(1, 1);
        lruOpt.put(2, 2);
        System.out.println("Opt get(1): " + lruOpt.get(1)); // returns 1
        lruOpt.put(3, 3); // evicts key 2
        System.out.println("Opt get(2): " + lruOpt.get(2)); // returns -1 (not found)
        lruOpt.put(4, 4); // evicts key 1
        System.out.println("Opt get(1): " + lruOpt.get(1)); // returns -1 (not found)
        System.out.println("Opt get(3): " + lruOpt.get(3)); // returns 3
        System.out.println("Opt get(4): " + lruOpt.get(4)); // returns 4
    }
}
