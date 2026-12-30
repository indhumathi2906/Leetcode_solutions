# Binary Search Trees & Iterators Study Guide

A structured 5-problem collection mastering controlled inorder iterators, two-child successor rewiring, range-pruning trim invariant, order-statistic augmentation, and Catalan subtree enumeration in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [230. Kth Smallest Element in a BST](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) | Early-Stop Inorder / Morris / Ranked Node | `O(H + k)` | `O(H)` / `O(1)` |
| [450. Delete Node in a BST](https://leetcode.com/problems/delete-node-in-a-bst/) | Successor Swap / `O(1)` Pointer Rewire | `O(H)` | `O(H)` / `O(1)` |
| [173. Binary Search Tree Iterator](https://leetcode.com/problems/binary-search-tree-iterator/) | Controlled Left-Spine Stack / Morris | `O(1)` amortized | `O(H)` / `O(1)` |
| [669. Trim a Binary Search Tree](https://leetcode.com/problems/trim-a-binary-search-tree/) | Recursive Range Prune / Iterative `O(1)` | `O(N)` | `O(H)` / `O(1)` |
| [95. Unique Binary Search Trees II](https://leetcode.com/problems/unique-binary-search-trees-ii/) | Memoized Range Product / Offset DP | `O(N * Catalan(N))` | `O(N * Catalan(N))` |
