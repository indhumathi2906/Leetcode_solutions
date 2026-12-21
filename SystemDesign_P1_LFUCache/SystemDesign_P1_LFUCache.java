package SystemDesign_P1_LFUCache;

import java.util.*;

/**
 * LeetCode 460: LFU Cache
 * Design a Least Frequently Used (LFU) cache with O(1) average time get and put,
 * breaking frequency ties by evicting the Least Recently Used key.
 */
public class SystemDesign_P1_LFUCache {

    private static class Node {
        final int key;
        int val;
        int freq;
        Node prev;
        Node next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
            this.freq = 1;
        }
    }

    private static class DoublyLinkedBucket {
        final Node head = new Node(-1, -1);
        final Node tail = new Node(-1, -1);
        int size = 0;

        DoublyLinkedBucket() {
            head.next = tail;
            tail.prev = head;
        }

        void addFirst(Node node) {
            node.next = head.next;
            node.prev = head;
            head.next.prev = node;
            head.next = node;
            size++;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--;
        }

        Node removeLast() {
            if (size == 0) return null;
            Node lru = tail.prev;
            remove(lru);
            return lru;
        }
    }

    private final int capacity;
    private int minFreq;
    private final Map<Integer, Node> keyToNode = new HashMap<>();
    private final Map<Integer, DoublyLinkedBucket> freqBuckets = new HashMap<>();

    /**
     * Approach 1: O(1) Dual HashMap + Doubly-Linked Frequency Buckets.
     */
    public SystemDesign_P1_LFUCache(int capacity) {
        this.capacity = capacity;
        this.minFreq = 0;
    }

    private void touch(Node node) {
        int oldFreq = node.freq;
        DoublyLinkedBucket oldBucket = freqBuckets.get(oldFreq);
        oldBucket.remove(node);
        if (oldFreq == minFreq && oldBucket.size == 0) {
            minFreq++;
        }
        node.freq = oldFreq + 1;
        freqBuckets.computeIfAbsent(node.freq, k -> new DoublyLinkedBucket()).addFirst(node);
    }

    public int get(int key) {
        Node node = keyToNode.get(key);
        if (node == null) return -1;
        touch(node);
        return node.val;
    }

    public void put(int key, int value) {
        if (capacity <= 0) return;
        Node existing = keyToNode.get(key);
        if (existing != null) {
            existing.val = value;
            touch(existing);
            return;
        }
        if (keyToNode.size() == capacity) {
            DoublyLinkedBucket minBucket = freqBuckets.get(minFreq);
            Node evicted = minBucket.removeLast();
            if (evicted != null) {
                keyToNode.remove(evicted.key);
            }
        }
        Node created = new Node(key, value);
        keyToNode.put(key, created);
        minFreq = 1;
        freqBuckets.computeIfAbsent(1, k -> new DoublyLinkedBucket()).addFirst(created);
    }
}
