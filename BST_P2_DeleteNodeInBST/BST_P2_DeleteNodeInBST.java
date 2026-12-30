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

    /**
     * Approach 1: Recursive Deletion Using Inorder Successor Replacement.
     * Time Complexity: O(H), Space Complexity: O(H).
     */
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            TreeNode successor = findMinNode(root.right);
            root.val = successor.val;
            root.right = deleteNode(root.right, successor.val);
        }
        return root;
    }
}
