package TreeBuild_P1_ConstructPreorderInorder;

import java.util.*;

/**
 * LeetCode 105: Construct Binary Tree from Preorder and Inorder Traversal
 * Reconstruct a unique binary tree from preorder and inorder arrays with distinct values.
 */
public class TreeBuild_P1_ConstructPreorderInorder {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length == 0
                || preorder.length != inorder.length) {
            return null;
        }
        return new TreeNode(preorder[0]);
    }
}
