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
        // Only advance minFreq when the last entry at the current minimum frequency moves up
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
        // Newly inserted keys always reset global minimum frequency back to 1
        minFreq = 1;
        freqBuckets.computeIfAbsent(1, k -> new DoublyLinkedBucket()).addFirst(created);
    }

    /**
     * Approach 2: LinkedHashSet Bucket LFU Cache Implementation (Concise JDK Variant).
     */
    public static class LinkedSetLFUCache {
        private final int cap;
        private int minFreq;
        private final Map<Integer, Integer> vals = new HashMap<>();
        private final Map<Integer, Integer> freqs = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

        public LinkedSetLFUCache(int capacity) {
            this.cap = capacity;
        }

        public int get(int key) {
            Integer val = vals.get(key);
            if (val == null) return -1;
            int f = freqs.get(key);
            buckets.get(f).remove(key);
            if (f == minFreq && buckets.get(f).isEmpty()) minFreq++;
            freqs.put(key, f + 1);
            buckets.computeIfAbsent(f + 1, k -> new LinkedHashSet<>()).add(key);
            return val;
        }

        public void put(int key, int value) {
            if (cap <= 0) return;
            if (vals.containsKey(key)) {
                vals.put(key, value);
                get(key);
                return;
            }
            if (vals.size() == cap) {
                int evictKey = buckets.get(minFreq).iterator().next();
                buckets.get(minFreq).remove(evictKey);
                vals.remove(evictKey);
                freqs.remove(evictKey);
            }
            vals.put(key, value);
            freqs.put(key, 1);
            minFreq = 1;
            buckets.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        }
    }

    /**
     * Helper: Return current minimum frequency present in the cache.
     */
    public int currentMinFrequency() {
        return keyToNode.isEmpty() ? 0 : minFreq;
    }

    /**
     * Helper: Return current number of cached entries.
     */
    public int size() {
        return keyToNode.size();
    }

    public static void main(String[] args) {
        SystemDesign_P1_LFUCache lfu = new SystemDesign_P1_LFUCache(2);
        LinkedSetLFUCache setLfu = new LinkedSetLFUCache(2);
        lfu.put(1, 1);
        lfu.put(2, 2);
        setLfu.put(1, 1);
        setLfu.put(2, 2);
        System.out.println("get(1): " + lfu.get(1) + " / " + setLfu.get(1));
        lfu.put(3, 3);
        setLfu.put(3, 3);
        System.out.println("get(2) evicted: " + lfu.get(2) + " / " + setLfu.get(2));
        System.out.println("get(3): " + lfu.get(3) + " | minFreq=" + lfu.currentMinFrequency()
                + ", size=" + lfu.size());
    }
}
