package LinkedList_P2_ReorderList;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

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

    // Approach 1: Split at middle, reverse tail half, then zip nodes alternately
    public void reorderListInPlace(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode second = reverse(slow.next);
        slow.next = null; // Cut first half cleanly to avoid cycles after zipping

        ListNode first = head;
        while (second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;
            first.next = second;
            second.next = tmp1;
            first = tmp1;
            second = tmp2;
        }
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null, curr = node;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    // Approach 2: Double-ended queue alternates polling back and front nodes
    public void reorderListDeque(ListNode head) {
        if (head == null || head.next == null) return;
        Deque<ListNode> deque = new ArrayDeque<>();
        ListNode curr = head.next;
        while (curr != null) {
            deque.offerLast(curr);
            curr = curr.next;
        }

        ListNode tail = head;
        boolean takeLast = true;
        while (!deque.isEmpty()) {
            tail.next = takeLast ? deque.pollLast() : deque.pollFirst();
            tail = tail.next;
            takeLast = !takeLast;
        }
        tail.next = null;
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
        LinkedList_P2_ReorderList solver = new LinkedList_P2_ReorderList();
        ListNode l1 = fromArray(1, 2, 3, 4, 5);
        ListNode l2 = fromArray(1, 2, 3, 4);
        solver.reorderListInPlace(l1);
        solver.reorderListDeque(l2);
        System.out.println("Test 1 Odd (In-Place): " + toList(l1));
        System.out.println("Test 2 Even (Deque):   " + toList(l2));
    }
}
