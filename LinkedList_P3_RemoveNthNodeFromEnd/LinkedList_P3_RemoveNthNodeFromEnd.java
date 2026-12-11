package LinkedList_P3_RemoveNthNodeFromEnd;

/**
 * LeetCode 19: Remove Nth Node From End of List
 *
 * Given the head of a linked list, remove the nth node from the end of the list
 * and return its head in a single pass.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class LinkedList_P3_RemoveNthNodeFromEnd {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null || n <= 0) {
            return head;
        }
        return removeNthOnePass(head, n);
    }

    public ListNode removeNthOnePass(ListNode head, int n) {
        return head;
    }
}
