# Binary Tree Construction & Structural Transformations Study Guide

A focused 5-problem collection mastering index-partitioned tree reconstruction, sentinel zero-map recursion, Morris O(1) tree threading, and depth-first silhouette projection in Java.

## Complexity & Pattern Matrix

| Problem | Pattern | Time | Space |
|---|---|---|---|
| [105. Construct Preorder + Inorder](https://leetcode.com/problems/construct-binary-tree-from-preorder-and-inorder-traversal/) | Inorder Split HashMap / Sentinel Stop | `O(N)` | `O(N)` / `O(H)` |
| [106. Construct Inorder + Postorder](https://leetcode.com/problems/construct-binary-tree-from-inorder-and-postorder-traversal/) | Reverse Postorder Right-First Builder | `O(N)` | `O(N)` / `O(H)` |
| [114. Flatten Binary Tree to Linked List](https://leetcode.com/problems/flatten-binary-tree-to-linked-list/) | Morris `O(1)` Rewiring / Reverse Post-Order | `O(N)` | `O(1)` |
| [199. Binary Tree Right Side View](https://leetcode.com/problems/binary-tree-right-side-view/) | Right-First DFS (`depth == view.size()`) | `O(N)` | `O(H)` |
| [99. Recover Binary Search Tree](https://leetcode.com/problems/recover-binary-search-tree/) | Morris Inorder `O(1)` Anomaly Swap | `O(N)` | `O(1)` |
