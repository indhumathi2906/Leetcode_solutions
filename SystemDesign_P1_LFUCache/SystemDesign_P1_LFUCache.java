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

    public SystemDesign_P1_LFUCache(int capacity) {
        this.capacity = capacity;
    }

    public int get(int key) {
        return -1;
    }

    public void put(int key, int value) {
    }
}
