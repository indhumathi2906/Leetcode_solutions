package LinkedList_P3_RemoveNthNodeFromEnd;

import java.util.ArrayList;
import java.util.List;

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
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i <= n; i++) {
            if (fast == null) return head;
            fast = fast.next;
        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }

    public ListNode removeNthTwoPass(ListNode head, int n) {
        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }
        if (n > length) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        curr = dummy;
        for (int i = 0; i < length - n; i++) {
            curr = curr.next;
        }
        curr.next = curr.next.next;
        return dummy.next;
    }

    public static ListNode fromArray(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    public static List<Integer> toList(ListNode head) {
        List<Integer> res = new ArrayList<>();
        while (head != null) { res.add(head.val); head = head.next; }
        return res;
    }

    public static void main(String[] args) {
        LinkedList_P3_RemoveNthNodeFromEnd solver = new LinkedList_P3_RemoveNthNodeFromEnd();
        System.out.println("One-Pass (n=2): " + toList(solver.removeNthOnePass(fromArray(1, 2, 3, 4, 5), 2)));
        System.out.println("Two-Pass (n=5): " + toList(solver.removeNthTwoPass(fromArray(1, 2, 3, 4, 5), 5)));
    }
}
