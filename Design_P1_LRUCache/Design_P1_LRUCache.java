package Design_P1_LRUCache;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * LeetCode 146: LRU Cache
 *
 * Design a data structure following Least Recently Used (LRU) eviction constraints
 * with O(1) average time complexity for both get(key) and put(key, value).
 *
 * Time Complexity: O(1) per get / put
 * Space Complexity: O(capacity)
 */
public class Design_P1_LRUCache {

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    // Approach 2: Standard-library LinkedHashMap with accessOrder=true
    public static class LinkedMapLRU extends LinkedHashMap<Integer, Integer> {
        private final int capacity;

        public LinkedMapLRU(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        public int getVal(int key) {
            return super.getOrDefault(key, -1);
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
            return size() > capacity;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    // Sentinel nodes eliminate null-checks during head insertions and tail evictions
    private final Node head;
    private final Node tail;

    public Design_P1_LRUCache(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacity must be non-negative");
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        removeNode(node);
        insertAfterHead(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (capacity == 0) return;
        Node existing = map.get(key);
        if (existing != null) {
            existing.value = value;
            removeNode(existing);
            insertAfterHead(existing);
            return;
        }
        if (map.size() == capacity) {
            Node lru = tail.prev; // Least recently used node always sits right before tail
            removeNode(lru);
            map.remove(lru.key);
        }
        Node created = new Node(key, value);
        insertAfterHead(created);
        map.put(key, created);
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAfterHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        Design_P1_LRUCache cache = new Design_P1_LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println("Test 1 get(1):         " + cache.get(1));
        cache.put(3, 3);
        System.out.println("Test 1 get(2) evicted: " + cache.get(2));
        cache.put(4, 4);
        System.out.println("Test 1 get(1) evicted: " + cache.get(1));
        System.out.println("Test 1 get(3):         " + cache.get(3));
        System.out.println("Test 1 get(4):         " + cache.get(4));
    }
}
