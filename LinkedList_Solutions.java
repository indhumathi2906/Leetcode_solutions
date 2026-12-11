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

    // 4. LeetCode 148: Sort List
    public static ListNode sortList(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode slow = head, fast = head.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        ListNode mid = slow.next; slow.next = null;
        return merge(sortList(head), sortList(mid));
    }

    private static ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val <= b.val) { tail.next = a; a = a.next; }
            else { tail.next = b; b = b.next; }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }

    // 5. LeetCode 25: Reverse Nodes in k-Group
    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode probe = head;
        for (int i = 0; i < k; i++) { if (probe == null) return head; probe = probe.next; }
        ListNode prev = reverseKGroup(probe, k), curr = head;
        for (int i = 0; i < k; i++) { ListNode nxt = curr.next; curr.next = prev; prev = curr; curr = nxt; }
        return prev;
    }

    private static ListNode build(int... vals) {
        ListNode d = new ListNode(0), t = d;
        for (int v : vals) { t.next = new ListNode(v); t = t.next; }
        return d.next;
    }

    private static List<Integer> dump(ListNode h) {
        List<Integer> res = new ArrayList<>();
        while (h != null) { res.add(h.val); h = h.next; }
        return res;
    }

    public static void main(String[] args) {
        ListNode c1 = new ListNode(1), c2 = new ListNode(2); c1.next = c2; c2.next = c1;
        System.out.println("P1 Cycle Entry: " + detectCycle(c1).val);
        ListNode r = build(1, 2, 3, 4); reorderList(r);
        System.out.println("P2 Reorder:     " + dump(r));
        System.out.println("P3 Remove 2nd:  " + dump(removeNthFromEnd(build(1, 2, 3, 4, 5), 2)));
        System.out.println("P4 Sort List:   " + dump(sortList(build(4, 2, 1, 3))));
        System.out.println("P5 K-Group (2): " + dump(reverseKGroup(build(1, 2, 3, 4, 5), 2)));
    }
}
