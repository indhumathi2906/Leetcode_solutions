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

    /**
     * Approach 1: Controlled Lazy-Inorder Stack Iterator.
     * Every tree node is pushed and popped once total -> O(1) amortized next().
     * Space Complexity: O(H).
     */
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
        TreeNode curr = stack.pop();
        if (curr.right != null) {
            pushLeftSpine(curr.right);
        }
        return curr.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }
}
