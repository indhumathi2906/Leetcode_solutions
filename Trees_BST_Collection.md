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
