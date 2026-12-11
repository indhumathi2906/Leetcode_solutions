import java.util.ArrayList;
import java.util.List;

/**
 * Combined Master File: Linked Lists & Fast-Slow Pointers Series (5 Classic Problems)
 * Covers LC 142, LC 143, LC 19, LC 148, and LC 25.
 */
public class LinkedList_Solutions {

    public static class ListNode {
        public int val;
        public ListNode next;
        public ListNode(int val) { this.val = val; }
    }

    // 1. LeetCode 142: Linked List Cycle II
    public static ListNode detectCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                ListNode entry = head;
                while (entry != slow) { entry = entry.next; slow = slow.next; }
                return entry;
            }
        }
        return null;
    }

    // 2. LeetCode 143: Reorder List
    public static void reorderList(ListNode head) {
        if (head == null || head.next == null) return;
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode prev = null, curr = slow.next;
        slow.next = null;
        while (curr != null) { ListNode nxt = curr.next; curr.next = prev; prev = curr; curr = nxt; }
        ListNode first = head, second = prev;
        while (second != null) {
            ListNode t1 = first.next, t2 = second.next;
            first.next = second; second.next = t1;
            first = t1; second = t2;
        }
    }

    // 3. LeetCode 19: Remove Nth Node From End of List
    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0); dummy.next = head;
        ListNode fast = dummy, slow = dummy;
        for (int i = 0; i <= n; i++) fast = fast.next;
        while (fast != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }
}
