package Design_P1_LRUCache;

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
}
