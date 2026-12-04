# Trees & Binary Search Trees Collection (5 Classic Problems)

A structured collection of 5 essential binary tree and BST problems in Java covering BFS level traversal, range validation, lowest common ancestor, preorder/BFS codecs, and post-order path DP.

## Problem Index & Complexity Matrix

| # | Problem | Solution File | Core Pattern | Time | Space |
|---|---|---|---|---|---|
| **P1** | [102. Binary Tree Level Order Traversal](https://leetcode.com/problems/binary-tree-level-order-traversal/) | [`Tree_P1_BinaryTreeLevelOrderTraversal.java`](./Tree_P1_BinaryTreeLevelOrderTraversal/Tree_P1_BinaryTreeLevelOrderTraversal.java) | BFS Queue, Depth DFS | $O(N)$ | $O(N)$ |
| **P2** | [98. Validate Binary Search Tree](https://leetcode.com/problems/validate-binary-search-tree/) | [`Tree_P2_ValidateBinarySearchTree.java`](./Tree_P2_ValidateBinarySearchTree/Tree_P2_ValidateBinarySearchTree.java) | Long Bounds, Inorder Stack, Morris | $O(N)$ | $O(H)$ / $O(1)$ |
| **P3** | [236. Lowest Common Ancestor of a Binary Tree](https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-tree/) | [`Tree_P3_LowestCommonAncestor.java`](./Tree_P3_LowestCommonAncestor/Tree_P3_LowestCommonAncestor.java) | Post-Order Split, Parent Map | $O(N)$ | $O(H)$ / $O(N)$ |
| **P4** | [297. Serialize and Deserialize Binary Tree](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/) | [`Tree_P4_SerializeDeserializeBinaryTree.java`](./Tree_P4_SerializeDeserializeBinaryTree/Tree_P4_SerializeDeserializeBinaryTree.java) | Preorder + `#`, BFS Codec | $O(N)$ | $O(N)$ |
| **P5** | [124. Binary Tree Maximum Path Sum](https://leetcode.com/problems/binary-tree-maximum-path-sum/) | [`Tree_P5_BinaryTreeMaxPathSum.java`](./Tree_P5_BinaryTreeMaxPathSum/Tree_P5_BinaryTreeMaxPathSum.java) | Post-Order Arch vs Branch DP | $O(N)$ | $O(H)$ |

## Pattern Breakdown & Study Notes

1. **Level-by-Level BFS vs Depth-Indexed DFS (LC 102)**:
   - Snapshotting `queue.size()` groups nodes cleanly by level; DFS with a `depth` parameter achieves the same ordering without a queue.
2. **Global Bounds vs Inorder Monotonicity (LC 98)**:
   - Use `Long.MIN_VALUE` and `Long.MAX_VALUE` bounds to avoid 32-bit overflow edge cases on `Integer.MIN_VALUE`/`Integer.MAX_VALUE` nodes.
3. **Post-Order Split Detection (LC 236)**:
   - When both left and right recursive calls return non-null, the current node is the lowest split point containing both targets.
4. **Sentinel-Preserving Tree Codecs (LC 297)**:
   - Recording `#` markers for null children makes preorder traversal self-delimiting so reconstruction runs in linear time.
5. **Arch Sum vs Downward Gain (LC 124)**:
   - Clamp negative child gains to `0` (`Math.max(0, gain)`), evaluate `node.val + left + right` for the global answer, and return `node.val + Math.max(left, right)` upward.
