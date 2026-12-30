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
}
