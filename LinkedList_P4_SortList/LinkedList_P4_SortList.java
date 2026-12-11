package LinkedList_P4_SortList;

import java.util.ArrayList;
import java.util.List;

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

    // Approach 1: Classic recursive top-down merge sort using O(log N) call stack
    public ListNode sortListTopDown(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode midPrev = findMidPrev(head);
        ListNode rightHead = midPrev.next;
        midPrev.next = null;

        ListNode leftSorted = sortListTopDown(head);
        ListNode rightSorted = sortListTopDown(rightHead);
        return merge(leftSorted, rightSorted);
    }

    // Approach 2: Bottom-up sub-list doubling achieves strict O(1) auxiliary space
    public ListNode sortListBottomUp(ListNode head) {
        if (head == null || head.next == null) return head;
        int length = 0;
        for (ListNode p = head; p != null; p = p.next) length++;

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        for (int size = 1; size < length; size <<= 1) {
            ListNode tail = dummy;
            ListNode curr = dummy.next;
            while (curr != null) {
                ListNode left = curr;
                ListNode right = splitAfter(left, size); // Cut after size nodes for left block
                curr = splitAfter(right, size);          // Cut after size nodes for right block
                tail.next = merge(left, right);
                while (tail.next != null) {
                    tail = tail.next;
                }
            }
        }
        return dummy.next;
    }

    private ListNode splitAfter(ListNode head, int count) {
        for (int i = 1; head != null && i < count; i++) {
            head = head.next;
        }
        if (head == null) return null;
        ListNode nextHead = head.next;
        head.next = null;
        return nextHead;
    }

    private ListNode findMidPrev(ListNode head) {
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                tail.next = l1;
                l1 = l1.next;
            } else {
                tail.next = l2;
                l2 = l2.next;
            }
            tail = tail.next;
        }
        tail.next = (l1 != null) ? l1 : l2;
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
        LinkedList_P4_SortList solver = new LinkedList_P4_SortList();
        System.out.println("Test 1 Top-Down:  " + toList(solver.sortListTopDown(fromArray(4, 2, 1, 3))));
        System.out.println("Test 2 Bottom-Up: " + toList(solver.sortListBottomUp(fromArray(-1, 5, 3, 4, 0))));
        System.out.println("Test 3 Empty:     " + toList(solver.sortList(null)));
    }
}
