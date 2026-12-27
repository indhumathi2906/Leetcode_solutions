package TreeBuild_P5_RecoverBST;

import java.util.*;

/**
 * LeetCode 99: Recover Binary Search Tree
 * Two nodes of a BST are swapped by mistake. Restore the BST in-place
 * without changing its structure.
 */
public class TreeBuild_P5_RecoverBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public void recoverTree(TreeNode root) {
        if (root == null) return;
        TreeNode first = null, second = null;
        if (first != null && second != null) {
            int tmp = first.val;
            first.val = second.val;
            second.val = tmp;
        }
    }
}
