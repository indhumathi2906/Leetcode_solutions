package TreeBuild_P3_FlattenBinaryTreeToList;

import java.util.*;

/**
 * LeetCode 114: Flatten Binary Tree to Linked List
 * Flatten a binary tree in-place into a right-skewed preorder linked list (left pointers null).
 */
public class TreeBuild_P3_FlattenBinaryTreeToList {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public void flatten(TreeNode root) {
        if (root == null) return;
        TreeNode curr = root;
        while (curr != null) {
            curr = curr.right;
        }
    }
}
