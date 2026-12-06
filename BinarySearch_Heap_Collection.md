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
