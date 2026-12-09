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
        return copyRandomListInterleaved(head);
    }

    // Approach 1: Two-pass HashMap associates every original node with its allocated copy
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

    // Approach 2: Interleave A -> A' -> B -> B' so random targets resolve in O(1) via curr.random.next
    public Node copyRandomListInterleaved(Node head) {
        if (head == null) return null;

        Node curr = head;
        while (curr != null) {
            Node clone = new Node(curr.val);
            clone.next = curr.next;
            curr.next = clone;
            curr = clone.next;
        }

        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }

        // Unweave cloned list while restoring original list next pointers intact
        Node pseudoHead = new Node(0);
        Node copyTail = pseudoHead;
        curr = head;
        while (curr != null) {
            Node clone = curr.next;
            curr.next = clone.next;
            copyTail.next = clone;
            copyTail = clone;
            curr = curr.next;
        }
        return pseudoHead.next;
    }

    public Node copyRandomListRecursive(Node head) {
        return cloneDFS(head, new HashMap<>());
    }

    private Node cloneDFS(Node node, Map<Node, Node> visited) {
        if (node == null) return null;
        if (visited.containsKey(node)) return visited.get(node);
        Node copy = new Node(node.val);
        visited.put(node, copy);
        copy.next = cloneDFS(node.next, visited);
        copy.random = cloneDFS(node.random, visited);
        return copy;
    }

    public static void main(String[] args) {
        Design_P2_CopyListWithRandomPointer solver = new Design_P2_CopyListWithRandomPointer();
        Node n1 = new Node(7);
        Node n2 = new Node(13);
        Node n3 = new Node(11);
        n1.next = n2; n2.next = n3;
        n2.random = n1; n3.random = n2;

        Node c1 = solver.copyRandomListInterleaved(n1);
        Node c2 = solver.copyRandomListHashMap(n1);
        Node c3 = solver.copyRandomListRecursive(n1);
        System.out.println("Test 1 Interleaved: " + (c1 != n1) + ", random=" + c1.next.random.val);
        System.out.println("Test 1 HashMap:     " + (c2 != n1) + ", random=" + c2.next.next.random.val);
        System.out.println("Test 1 Recursive:   " + (c3 != n1) + ", val=" + c3.val);
        System.out.println("Test 2 Null Head:   " + solver.copyRandomList(null));
    }
}
