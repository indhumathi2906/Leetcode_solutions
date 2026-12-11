# Linked Lists & Fast-Slow Pointers Collection (5 Classic Problems)

A structured collection of 5 essential linked list pointer-manipulation problems in Java covering Floyd cycle entry, in-place list reordering, one-pass gap deletion, $O(1)$-space merge sort, and $k$-group reversal.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [142. Linked List Cycle II](https://leetcode.com/problems/linked-list-cycle-ii/) | [`LinkedList_P1_LinkedListCycleII.java`](./LinkedList_P1_LinkedListCycleII/LinkedList_P1_LinkedListCycleII.java) | Floyd's Tortoise-Hare, HashSet | $O(N)$ | $O(1)$ |
| **P2** | [143. Reorder List](https://leetcode.com/problems/reorder-list/) | [`LinkedList_P2_ReorderList.java`](./LinkedList_P2_ReorderList/LinkedList_P2_ReorderList.java) | Split-Reverse-Zip, Deque | $O(N)$ | $O(1)$ |
| **P3** | [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/) | [`LinkedList_P3_RemoveNthNodeFromEnd.java`](./LinkedList_P3_RemoveNthNodeFromEnd/LinkedList_P3_RemoveNthNodeFromEnd.java) | One-Pass Gap-$N$, Dummy Head | $O(N)$ | $O(1)$ |
| **P4** | [148. Sort List](https://leetcode.com/problems/sort-list/) | [`LinkedList_P4_SortList.java`](./LinkedList_P4_SortList/LinkedList_P4_SortList.java) | Top-Down & Bottom-Up Merge Sort | $O(N \log N)$ | $O(\log N)$ / $O(1)$ |
| **P5** | [25. Reverse Nodes in k-Group](https://leetcode.com/problems/reverse-nodes-in-k-group/) | [`LinkedList_P5_ReverseNodesInKGroup.java`](./LinkedList_P5_ReverseNodesInKGroup/LinkedList_P5_ReverseNodesInKGroup.java) | Iterative Group Rewire, Recursive | $O(N)$ | $O(1)$ |

## Pattern Breakdown & Study Notes

1. **Floyd Distance Congruence (LC 142)**:
   - Once `slow` and `fast` meet inside the cycle, resetting one pointer to `head` and stepping both by 1 brings them together at the cycle entry.
2. **Clean Half-List Termination (LC 143)**:
   - Always set `slow.next = null` before reversing the second half so interleaved pointers never form a cycle.
3. **Dummy Sentinel Uniformity (LC 19)**:
   - Starting both `slow` and `fast` at a dummy node before `head` handles head removal without special cases.
4. **Bottom-Up Sub-List Doubling (LC 148)**:
   - Splitting and merging runs of size `1, 2, 4, ...` achieves $O(N \log N)$ runtime with strict $O(1)$ auxiliary space.
5. **Group Boundary Stitching (LC 25)**:
   - Reversing each $k$-node slice directly onto `groupNext` and updating `groupPrev.next` avoids re-scanning reversed tails.
