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

    /**
     * Approach 1: Morris-Style O(1) Space In-Place Predecessor Rewiring.
     * Links rightmost node of `curr.left` to `curr.right`, then promotes `curr.left` to `curr.right`.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public void flatten(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode predecessor = curr.left;
                while (predecessor.right != null) {
                    predecessor = predecessor.right;
                }
                predecessor.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }
}
