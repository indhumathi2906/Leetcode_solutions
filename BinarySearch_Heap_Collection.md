# Binary Search & Heap Collection (5 Classic Problems)

A structured collection of 5 foundational binary search and priority queue problems in Java covering rotated array search, median partitioning, $K$-th selection, streaming medians, and $K$-way list merging.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [33. Search in Rotated Sorted Array](https://leetcode.com/problems/search-in-rotated-sorted-array/) | [`SearchHeap_P1_SearchRotatedSortedArray.java`](./SearchHeap_P1_SearchRotatedSortedArray/SearchHeap_P1_SearchRotatedSortedArray.java) | Modified Binary Search, Pivot Search | $O(\log N)$ | $O(1)$ |
| **P2** | [4. Median of Two Sorted Arrays](https://leetcode.com/problems/median-of-two-sorted-arrays/) | [`SearchHeap_P2_MedianOfTwoSortedArrays.java`](./SearchHeap_P2_MedianOfTwoSortedArrays/SearchHeap_P2_MedianOfTwoSortedArrays.java) | Binary Partition, Kth Elimination | $O(\log \min(M, N))$ | $O(1)$ |
| **P3** | [215. Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/) | [`SearchHeap_P3_KthLargestElementInArray.java`](./SearchHeap_P3_KthLargestElementInArray/SearchHeap_P3_KthLargestElementInArray.java) | Min-Heap, 3-Way Quickselect, Counting | $O(N \log K)$ / $O(N)$ | $O(K)$ / $O(1)$ |
| **P4** | [295. Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/) | [`SearchHeap_P4_FindMedianFromDataStream.java`](./SearchHeap_P4_FindMedianFromDataStream/SearchHeap_P4_FindMedianFromDataStream.java) | Dual Heap, TreeMap Frequency | $O(\log N)$ add / $O(1)$ query | $O(N)$ |
| **P5** | [23. Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/) | [`SearchHeap_P5_MergeKSortedLists.java`](./SearchHeap_P5_MergeKSortedLists/SearchHeap_P5_MergeKSortedLists.java) | K-Way Min-Heap, Divide & Conquer | $O(N \log K)$ | $O(K)$ / $O(1)$ |

## Pattern Breakdown & Study Notes

1. **Sorted-Half Identification (LC 33)**:
   - At every midpoint in a rotated array without duplicates, either `[left..mid]` or `[mid..right]` is strictly sorted; compare `target` against that sorted range to discard half the search space.
2. **Symmetric Cut Partitioning (LC 4)**:
   - Binary search the cut index `i` on the shorter array so `i + j = (m + n + 1) / 2` and verify `max(left) <= min(right)`.
3. **Top-K Heap vs 3-Way Quickselect (LC 215)**:
   - Use a size-$K$ Min-Heap for streaming inputs and 3-way Dutch National Flag Quickselect for linear expected time on static arrays with duplicates.
4. **Balanced Two-Heap Ordering (LC 295)**:
   - Always pass incoming values through `lowerMaxHeap` into `upperMinHeap`, then rebalance sizes so `lowerMaxHeap.size() >= upperMinHeap.size()`.
5. **Pairwise Interval Doubling (LC 23)**:
   - Pairing lists at step `interval *= 2` achieves the same $O(N \log K)$ bound as a Min-Heap without heap allocation overhead.
