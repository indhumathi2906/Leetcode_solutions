package LinkedList_P1_LinkedListCycleII;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 142: Linked List Cycle II
 *
 * Given the head of a linked list, return the node where the cycle begins,
 * or null if there is no cycle, using O(1) extra space.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) Floyd's cycle detection / O(N) HashSet
 */
public class LinkedList_P1_LinkedListCycleII {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }
    }

    public ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        return detectCycleFloyd(head);
    }

    public ListNode detectCycleFloyd(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) {
                    entry = entry.next;
                    slow = slow.next;
                }
                return entry;
            }
        }
        return null;
    }

    public ListNode detectCycleHashSet(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode curr = head;
        while (curr != null) {
            if (!visited.add(curr)) {
                return curr;
            }
            curr = curr.next;
        }
        return null;
    }

    public int cycleLength(ListNode head) {
        ListNode entry = detectCycleFloyd(head);
        if (entry == null) return 0;
        int len = 1;
        ListNode curr = entry.next;
        while (curr != entry) {
            len++;
            curr = curr.next;
        }
        return len;
    }
}
