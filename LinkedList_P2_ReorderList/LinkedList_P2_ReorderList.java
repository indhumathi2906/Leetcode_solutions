package LinkedList_P2_ReorderList;

/**
 * LeetCode 143: Reorder List
 *
 * Given the head of a singly linked list L0 -> L1 -> ... -> Ln,
 * reorder it in-place to L0 -> Ln -> L1 -> Ln-1 -> ...
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) in-place split-reverse-merge / O(N) Deque
 */
public class LinkedList_P2_ReorderList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public void reorderList(ListNode head) {
        if (head == null || head.next == null || head.next.next == null) {
            return;
        }
        reorderListInPlace(head);
    }

    public void reorderListInPlace(ListNode head) {
    }
}
