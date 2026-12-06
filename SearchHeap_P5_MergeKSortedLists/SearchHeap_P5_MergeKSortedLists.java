package SearchHeap_P5_MergeKSortedLists;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * LeetCode 23: Merge k Sorted Lists
 *
 * You are given an array of k linked-lists, each sorted in ascending order.
 * Merge all the linked-lists into one sorted linked-list and return its head.
 *
 * Time Complexity: O(N log K)
 * Space Complexity: O(K) heap / O(1) iterative divide-and-conquer
 */
public class SearchHeap_P5_MergeKSortedLists {

    public static class ListNode {
        public int val;
        public ListNode next;

        public ListNode(int val) {
            this.val = val;
        }

        public ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        return mergeKListsHeap(lists);
    }

    // Approach 1: Min-heap tracks at most k active heads for O(N log K) total extractions
    public ListNode mergeKListsHeap(ListNode[] lists) {
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a.val));
        for (ListNode head : lists) {
            if (head != null) {
                minHeap.offer(head);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        while (!minHeap.isEmpty()) {
            ListNode smallest = minHeap.poll();
            tail.next = smallest;
            tail = tail.next;
            if (smallest.next != null) {
                minHeap.offer(smallest.next);
            }
        }
        return dummy.next;
    }

    // Approach 2: Bottom-up interval doubling merges lists in log(K) rounds with O(1) auxiliary space
    public ListNode mergeKListsDivideConquer(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;
        ListNode[] work = lists.clone();
        int interval = 1;
        while (interval < work.length) {
            for (int i = 0; i + interval < work.length; i += interval * 2) {
                work[i] = mergeTwoLists(work[i], work[i + interval]);
            }
            interval *= 2;
        }
        return work[0];
    }

    private ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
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
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int v : vals) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    public static List<Integer> toList(ListNode head) {
        List<Integer> res = new ArrayList<>();
        while (head != null) {
            res.add(head.val);
            head = head.next;
        }
        return res;
    }

    public static void main(String[] args) {
        SearchHeap_P5_MergeKSortedLists solver = new SearchHeap_P5_MergeKSortedLists();
        ListNode[] lists1 = {fromArray(1, 4, 5), fromArray(1, 3, 4), fromArray(2, 6)};
        ListNode[] lists2 = {fromArray(1, 4, 5), fromArray(1, 3, 4), fromArray(2, 6)};
        System.out.println("Test 1 Heap Merge:    " + toList(solver.mergeKListsHeap(lists1)));
        System.out.println("Test 2 DivideConquer: " + toList(solver.mergeKListsDivideConquer(lists2)));
        System.out.println("Test 3 Empty Input:   " + solver.mergeKLists(new ListNode[0]));
    }
}
