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

## Key Mental Models

1. **Lazy Controlled Recursion via Left-Spine Stack (LC 230, LC 173):** Instead of flattening all `N` nodes upfront (`O(N)` space), push strictly the left spine (`<= H` nodes). Whenever popping a node, lazily push the left spine of its right child. Each node enters and leaves the stack once -> `O(1)` amortized.
2. **Deleting Two-Child Nodes Preserves Order (LC 450):** Replacing a 2-child node with its *inorder successor* (leftmost descendant of `right`) guarantees the replacement is strictly larger than all left descendants and smaller than all remaining right descendants.
3. **Discarding Entire Out-of-Range Subtrees (LC 669):** In `trimBST`, when `root.val < low`, every value in `root.left` is also strictly `< low`, so the entire left branch is pruned at zero extra traversal cost.
4. **Structural Subtree Isomorphism & Catalan Counting (LC 95):** Any contiguous key range `[a .. a + len - 1]` produces the exact same tree shapes as `[1 .. len]`, shifted by `+(a - 1)` — letting bottom-up DP reuse immutable left subtrees and offset-clone right subtrees cleanly.
