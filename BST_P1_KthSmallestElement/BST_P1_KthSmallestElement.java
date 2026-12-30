package BST_P1_KthSmallestElement;

import java.util.*;

/**
 * LeetCode 230: Kth Smallest Element in a BST
 * Return the kth smallest (1-indexed) node value inside a Binary Search Tree.
 */
public class BST_P1_KthSmallestElement {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Iterative Stack Inorder Traversal with Early Termination.
     * Stops as soon as the k-th inorder element is popped.
     * Time Complexity: O(H + k), Space Complexity: O(H).
     */
    public int kthSmallest(TreeNode root, int k) {
        if (root == null || k <= 0) return -1;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        int remaining = k;

        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if (--remaining == 0) {
                return curr.val;
            }
            curr = curr.right;
        }
        return -1;
    }

    /**
     * Approach 2: Morris O(1)-Space Inorder Traversal.
     * Finds kth smallest using temporary predecessor threads (restoring every link before exit).
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public int kthSmallestMorris(TreeNode root, int k) {
        TreeNode curr = root;
        int count = 0;
        int ans = -1;

        while (curr != null) {
            if (curr.left == null) {
                // Complete full Morris traversal without early return so every temporary thread is cleaned up
                if (++count == k) ans = curr.val;
                curr = curr.right;
            } else {
                TreeNode pred = curr.left;
                while (pred.right != null && pred.right != curr) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = curr;
                    curr = curr.left;
                } else {
                    pred.right = null;
                    if (++count == k) ans = curr.val;
                    curr = curr.right;
                }
            }
        }
        return ans;
    }

    /**
     * Approach 3: Augmented Order-Statistic BST Node Storing Subtree Size (`O(H)` Queries).
     * Ideal for dynamic BSTs with frequent inserts/deletes interleaved with kth queries.
     */
    public static class RankedBstNode {
        int val;
        int size = 1;
        RankedBstNode left, right;

        RankedBstNode(int val) {
            this.val = val;
        }

        static RankedBstNode insert(RankedBstNode root, int val) {
            if (root == null) return new RankedBstNode(val);
            if (val < root.val) root.left = insert(root.left, val);
            else root.right = insert(root.right, val);
            root.size = 1 + sizeOf(root.left) + sizeOf(root.right);
            return root;
        }

        static int kth(RankedBstNode node, int k) {
            while (node != null) {
                // Left subtree size directly determines whether k-th element lies left, at root, or right
                int leftSize = sizeOf(node.left);
                if (k == leftSize + 1) return node.val;
                if (k <= leftSize) {
                    node = node.left;
                } else {
                    k -= leftSize + 1;
                    node = node.right;
                }
            }
            return -1;
        }

        private static int sizeOf(RankedBstNode n) {
            return n == null ? 0 : n.size;
        }
    }

    /**
     * Helper: Find k-th LARGEST element in a BST via reverse inorder traversal (Right -> Node -> Left).
     */
    public int kthLargest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        int remaining = k;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.right;
            }
            curr = stack.pop();
            if (--remaining == 0) return curr.val;
            curr = curr.left;
        }
        return -1;
    }

    public static void main(String[] args) {
        BST_P1_KthSmallestElement solver = new BST_P1_KthSmallestElement();
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);

        RankedBstNode ranked = null;
        for (int v : new int[]{5, 3, 6, 2, 4, 1}) {
            ranked = RankedBstNode.insert(ranked, v);
        }
        System.out.println("Iterative 3rd Smallest: " + solver.kthSmallest(root, 3));
        System.out.println("Morris 3rd Smallest: " + solver.kthSmallestMorris(root, 3));
        System.out.println("Ranked BST 3rd Smallest: " + RankedBstNode.kth(ranked, 3));
        System.out.println("2nd Largest: " + solver.kthLargest(root, 2));
    }
}
