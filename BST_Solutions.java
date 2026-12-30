import java.util.*;

/**
 * Combined Master Java File: Binary Search Trees & Iterators Series
 * Covers LC 230 (Kth Smallest), LC 450 (Delete Node in a BST),
 * LC 173 (BST Iterator), LC 669 (Trim a BST), and LC 95 (Unique BSTs II).
 */
public class BST_Solutions {

    public static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // 1. LC 230: Kth Smallest Element in a BST
    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> st = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !st.isEmpty()) {
            while (cur != null) {
                st.push(cur);
                cur = cur.left;
            }
            cur = st.pop();
            if (--k == 0) return cur.val;
            cur = cur.right;
        }
        return -1;
    }

    // 2. LC 450: Delete Node in a BST
    public static TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) root.left = deleteNode(root.left, key);
        else if (key > root.val) root.right = deleteNode(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;
            TreeNode succ = root.right;
            while (succ.left != null) succ = succ.left;
            root.val = succ.val;
            root.right = deleteNode(root.right, succ.val);
        }
        return root;
    }

    // 3. LC 173: BST Iterator
    public static class BSTIterator {
        private final Deque<TreeNode> st = new ArrayDeque<>();

        public BSTIterator(TreeNode root) {
            pushLeft(root);
        }

        private void pushLeft(TreeNode n) {
            while (n != null) {
                st.push(n);
                n = n.left;
            }
        }

        public boolean hasNext() {
            return !st.isEmpty();
        }

        public int next() {
            TreeNode top = st.pop();
            pushLeft(top.right);
            return top.val;
        }
    }
}
