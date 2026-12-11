package LinkedList_P4_SortList;

/**
 * LeetCode 148: Sort List
 *
 * Given the head of a linked list, return the list after sorting it in ascending order
 * in O(N log N) time.
 *
 * Time Complexity: O(N log N)
 * Space Complexity: O(log N) top-down / O(1) bottom-up merge sort
 */
public class LinkedList_P4_SortList {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode sortList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        return sortListBottomUp(head);
    }

    public ListNode sortListBottomUp(ListNode head) {
        return head;
    }
}
