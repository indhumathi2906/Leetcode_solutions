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

    private final Deque<TreeNode> stack = new ArrayDeque<>();

    public BST_P3_BSTIterator(TreeNode root) {
        pushLeftSpine(root);
    }

    private void pushLeftSpine(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }

    public int next() {
        return -1;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
