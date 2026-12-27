package TreeBuild_P2_ConstructInorderPostorder;

import java.util.*;

/**
 * LeetCode 106: Construct Binary Tree from Inorder and Postorder Traversal
 * Reconstruct the unique binary tree from inorder and postorder arrays.
 */
public class TreeBuild_P2_ConstructInorderPostorder {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || postorder == null || inorder.length == 0
                || inorder.length != postorder.length) {
            return null;
        }
        return new TreeNode(postorder[postorder.length - 1]);
    }
}
