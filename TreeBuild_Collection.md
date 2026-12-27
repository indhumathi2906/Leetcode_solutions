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

## Key Mental Models

1. **Cursor Order Dictates Child Construction Order (LC 105, LC 106):** Preorder (`Root -> Left -> Right`) advancing forward requires building `root.left` before `root.right`. Postorder (`Left -> Right -> Root`) read backward gives (`Root -> Right -> Left`), requiring `root.right` before `root.left`.
2. **Eliminating the Inorder HashMap via Stop Sentinels (LC 105, LC 106):** Passing the ancestor's value as a stop boundary tells `buildWithStop()` when an inorder subtree finishes without allocating any `HashMap`.
3. **Morris Predecessor Threading in `O(1)` Space (LC 114, LC 99):** Finding the rightmost node of `curr.left` either lets us permanently splice `curr.right` for tree flattening (LC 114) or temporarily thread back to `curr` for stackless inorder traversal (LC 99).
4. **One Inversion vs Two Inversions in Swapped BSTs (LC 99):** An adjacent swap `[1, 3, 2, 4]` produces a single dip (`3 > 2`), while a separated swap `[6, 2, 3, 4, 5, 1]` produces two (`6 > 2` and `5 > 1`). Recording `first = prev` only once and updating `second = curr` on every violation handles both identically!
