package Design_P1_LRUCache;

import java.util.HashMap;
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

    private final int capacity;
    private final Map<Integer, Node> map;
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
}
