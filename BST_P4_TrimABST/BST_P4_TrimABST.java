package BST_P4_TrimABST;

import java.util.*;

/**
 * LeetCode 669: Trim a Binary Search Tree
 * Trim a BST so all remaining node values lie inside inclusive range [low, high],
 * preserving relative ancestor structure of kept nodes.
 */
public class BST_P4_TrimABST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Recursive BST Range Pruning.
     * Drops entire left subtree when root.val < low, and entire right when root.val > high.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null || low > high) return null;
        if (root.val < low) {
            return trimBST(root.right, low, high);
        }
        if (root.val > high) {
            return trimBST(root.left, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }
}
