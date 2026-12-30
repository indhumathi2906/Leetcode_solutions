package BST_P2_DeleteNodeInBST;

import java.util.*;

/**
 * LeetCode 450: Delete Node in a BST
 * Delete a node with the given key from a BST in O(H) time while preserving BST validity.
 */
public class BST_P2_DeleteNodeInBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode findMinNode(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        return root;
    }
}
