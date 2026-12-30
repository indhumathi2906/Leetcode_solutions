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

    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null || low > high) return null;
        return root;
    }
}
