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
        // Defer pushing right subtree's left spine until `curr` itself is visited
        if (curr.right != null) {
            pushLeftSpine(curr.right);
        }
        return curr.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    /**
     * Approach 2: Bidirectional Stack Iterator (Forward Ascending + Backward Descending).
     * Enables O(H)-space Two-Sum in BST (LC 653) and peekable range scans.
     */
    public static class BidirectionalBSTIterator {
        private final Deque<TreeNode> fwd = new ArrayDeque<>();
        private final Deque<TreeNode> rev = new ArrayDeque<>();

        public BidirectionalBSTIterator(TreeNode root) {
            pushLeft(root);
            pushRight(root);
        }

        private void pushLeft(TreeNode n) {
            while (n != null) {
                fwd.push(n);
                n = n.left;
            }
        }

        private void pushRight(TreeNode n) {
            while (n != null) {
                rev.push(n);
                n = n.right;
            }
        }

        public boolean hasNext() {
            return !fwd.isEmpty();
        }

        public boolean hasPrev() {
            return !rev.isEmpty();
        }

        public int peekNext() {
            return fwd.peek().val;
        }

        public int peekPrev() {
            return rev.peek().val;
        }

        public int next() {
            TreeNode n = fwd.pop();
            pushLeft(n.right);
            return n.val;
        }

        public int prev() {
            TreeNode n = rev.pop();
            pushRight(n.left);
            return n.val;
        }
    }

    /**
     * Approach 3: O(1)-Space Lazy Morris Inorder Iterator (Zero Stack Space).
     */
    public static class MorrisBSTIterator {
        private TreeNode curr;

        public MorrisBSTIterator(TreeNode root) {
            this.curr = root;
        }

        public boolean hasNext() {
            return curr != null;
        }

        public int next() {
            int val = 0;
            while (curr != null) {
                if (curr.left == null) {
                    val = curr.val;
                    curr = curr.right;
                    break;
                }
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) pred = pred.right;
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    val = curr.val;
                    curr = curr.right;
                    break;
                }
            }
            return val;
        }
    }

    /**
     * Helper: Solve Two Sum IV (LeetCode 653) in O(N) time and O(H) space using BidirectionalBSTIterator.
     */
    public static boolean findTargetTwoSum(TreeNode root, int target) {
        if (root == null) return false;
        BidirectionalBSTIterator it = new BidirectionalBSTIterator(root);
        int left = it.next();
        int right = it.prev();
        // Strict `left < right` avoids pairing a single BST node with itself
        while (left < right) {
            int sum = left + right;
            if (sum == target) return true;
            if (sum < target) left = it.next();
            else right = it.prev();
        }
        return false;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(7);
        root.left = new TreeNode(3);
        root.right = new TreeNode(15);
        root.right.left = new TreeNode(9);
        root.right.right = new TreeNode(20);

        BST_P3_BSTIterator stackIt = new BST_P3_BSTIterator(root);
        List<Integer> out = new ArrayList<>();
        while (stackIt.hasNext()) out.add(stackIt.next());
        System.out.println("Lazy Stack Inorder: " + out);

        MorrisBSTIterator morrisIt = new MorrisBSTIterator(root);
        List<Integer> morrisOut = new ArrayList<>();
        while (morrisIt.hasNext()) morrisOut.add(morrisIt.next());
        System.out.println("Morris O(1) Inorder: " + morrisOut);

        System.out.println("TwoSum == 24 (9 + 15): " + findTargetTwoSum(root, 24));
    }
}
