package Design_P2_CopyListWithRandomPointer;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 138: Copy List with Random Pointer
 *
 * Construct a deep copy of a linked list where each node contains an additional
 * random pointer which could point to any node in the list or null.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N) HashMap / O(1) interleaved cloning
 */
public class Design_P2_CopyListWithRandomPointer {

    public static class Node {
        public int val;
        public Node next;
        public Node random;

        public Node(int val) {
            this.val = val;
        }
    }

    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        return copyRandomListHashMap(head);
    }

    public Node copyRandomListHashMap(Node head) {
        if (head == null) return null;
        Map<Node, Node> clones = new HashMap<>();
        Node curr = head;
        while (curr != null) {
            clones.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        curr = head;
        while (curr != null) {
            Node copy = clones.get(curr);
            copy.next = clones.get(curr.next);
            copy.random = clones.get(curr.random);
            curr = curr.next;
        }
        return clones.get(head);
    }
}
