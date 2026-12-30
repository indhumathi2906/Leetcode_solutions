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

    public int kthSmallest(TreeNode root, int k) {
        if (root == null || k <= 0) return -1;
        return root.val;
    }
}
