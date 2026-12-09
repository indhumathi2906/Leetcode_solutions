package Design_P2_CopyListWithRandomPointer;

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

    public Node copyRandomListInterleaved(Node head) {
        return null;
    }
}
