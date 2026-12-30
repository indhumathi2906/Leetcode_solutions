package BST_P3_BSTIterator;

import java.util.*;

/**
 * LeetCode 173: Binary Search Tree Iterator
 * Implement an inorder iterator over a BST using O(H) memory,
 * supporting next() and hasNext() in amortized O(1) time.
 */
public class BST_P3_BSTIterator {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public BST_P3_BSTIterator(TreeNode root) {
    }

    public int next() {
        return -1;
    }

    public boolean hasNext() {
        return false;
    }
}
