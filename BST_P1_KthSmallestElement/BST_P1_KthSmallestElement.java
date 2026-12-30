package BST_P1_KthSmallestElement;

import java.util.*;

/**
 * LeetCode 230: Kth Smallest Element in a BST
 * Return the kth smallest (1-indexed) node value inside a Binary Search Tree.
 */
public class BST_P1_KthSmallestElement {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Iterative Stack Inorder Traversal with Early Termination.
     * Stops as soon as the k-th inorder element is popped.
     * Time Complexity: O(H + k), Space Complexity: O(H).
     */
    public int kthSmallest(TreeNode root, int k) {
        if (root == null || k <= 0) return -1;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        int remaining = k;

        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if (--remaining == 0) {
                return curr.val;
            }
            curr = curr.right;
        }
        return -1;
    }

    /**
     * Approach 2: Morris O(1)-Space Inorder Traversal.
     * Finds kth smallest using temporary predecessor threads (restoring every link before exit).
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int kthSmallestMorris(TreeNode root, int k) {
        TreeNode curr = root;
        int count = 0;
        int ans = -1;

        while (curr != null) {
            if (curr.left == null) {
                if (++count == k) ans = curr.val;
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    if (++count == k) ans = curr.val;
                    curr = curr.right;
                }
            }
        }
        return ans;
    }

    /**
     * Approach 3: Augmented Order-Statistic BST Node Storing Subtree Size (`O(H)` Queries).
     * Ideal for dynamic BSTs with frequent inserts/deletes interleaved with kth queries.
     */
    public static class RankedBstNode {
        int val;
        int size = 1;
        RankedBstNode left, right;

        RankedBstNode(int val) {
            this.val = val;
        }

        static RankedBstNode insert(RankedBstNode root, int val) {
            if (root == null) return new RankedBstNode(val);
            if (val < root.val) root.left = insert(root.left, val);
            else root.right = insert(root.right, val);
            root.size = 1 + sizeOf(root.left) + sizeOf(root.right);
            return root;
        }

        static int kth(RankedBstNode node, int k) {
            while (node != null) {
                int leftSize = sizeOf(node.left);
                if (k == leftSize + 1) return node.val;
                if (k <= leftSize) {
                    node = node.left;
                } else {
                    k -= leftSize + 1;
                    node = node.right;
                }
            }
            return -1;
        }

        private static int sizeOf(RankedBstNode n) {
            return n == null ? 0 : n.size;
        }
    }

    /**
     * Helper: Find k-th LARGEST element in a BST via reverse inorder traversal (Right -> Node -> Left).
     */
    public int kthLargest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        int remaining = k;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.right;
            }
            curr = stack.pop();
            if (--remaining == 0) return curr.val;
            curr = curr.left;
        }
        return -1;
    }
}
