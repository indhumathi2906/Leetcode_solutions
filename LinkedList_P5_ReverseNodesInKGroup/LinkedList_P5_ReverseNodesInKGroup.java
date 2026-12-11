package LinkedList_P5_ReverseNodesInKGroup;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 25: Reverse Nodes in k-Group
 *
 * Given the head of a linked list, reverse the nodes of the list k at a time
 * and return the modified list, leaving trailing nodes (< k) in original order.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) iterative / O(N / K) recursive
 */
public class LinkedList_P5_ReverseNodesInKGroup {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k <= 1) {
            return head;
        }
        return reverseKGroupIterative(head, k);
    }

    // Approach 1: Reverse each k-node slice directly onto groupNext, then rewire groupPrev
    public ListNode reverseKGroupIterative(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            ListNode kth = getKthNode(groupPrev, k);
            if (kth == null) break; // Fewer than k nodes remain; leave trailing suffix unchanged

            ListNode groupNext = kth.next;
            ListNode prev = groupNext;
            ListNode curr = groupPrev.next;
            while (curr != groupNext) {
                ListNode tmp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = tmp;
            }

            ListNode newGroupTail = groupPrev.next; // Original head of this slice becomes tail
            groupPrev.next = kth;
            groupPrev = newGroupTail;
        }
        return dummy.next;
    }

    private ListNode getKthNode(ListNode start, int k) {
        ListNode curr = start;
        while (curr != null && k > 0) {
            curr = curr.next;
            k--;
        }
        return curr;
    }

    // Approach 2: Recursively reverse suffix first, then prepend k reversed nodes onto it
    public ListNode reverseKGroupRecursive(ListNode head, int k) {
        ListNode probe = head;
        for (int i = 0; i < k; i++) {
            if (probe == null) return head;
            probe = probe.next;
        }

        ListNode prev = reverseKGroupRecursive(probe, k);
        ListNode curr = head;
        for (int i = 0; i < k; i++) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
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
        LinkedList_P5_ReverseNodesInKGroup solver = new LinkedList_P5_ReverseNodesInKGroup();
        System.out.println("Test 1 Iterative (k=2): " + toList(solver.reverseKGroupIterative(fromArray(1, 2, 3, 4, 5), 2)));
        System.out.println("Test 2 Recursive (k=3): " + toList(solver.reverseKGroupRecursive(fromArray(1, 2, 3, 4, 5), 3)));
        System.out.println("Test 3 k=1 No-Op:      " + toList(solver.reverseKGroup(fromArray(1, 2), 1)));
    }
}
