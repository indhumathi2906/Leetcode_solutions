package BST_P4_TrimABST;

import java.util.*;

/**
 * LeetCode 669: Trim a Binary Search Tree
 * Trim a BST so all remaining node values lie inside inclusive range [low, high],
 * preserving relative ancestor structure of kept nodes.
 */
public class BST_P4_TrimABST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Recursive BST Range Pruning.
     * Drops entire left subtree when root.val < low, and entire right when root.val > high.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null || low > high) return null;
        // All values in root.left are < root.val < low, so discard root + root.left entirely
        if (root.val < low) {
            return trimBST(root.right, low, high);
        }
        if (root.val > high) {
            return trimBST(root.left, low, high);
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }

    /**
     * Approach 2: True Iterative O(1)-Space BST Trimming.
     * First locates the valid root inside [low, high], then iteratively trims left & right spines.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public TreeNode trimBSTIterative(TreeNode root, int low, int high) {
        while (root != null && (root.val < low || root.val > high)) {
            root = (root.val < low) ? root.right : root.left;
        }
        if (root == null) return null;

        TreeNode leftWalk = root;
        while (leftWalk.left != null) {
            // Once inside valid root, left descendants can never exceed `high`; only `< low` need trimming
            if (leftWalk.left.val < low) {
                leftWalk.left = leftWalk.left.right;
            } else {
                leftWalk = leftWalk.left;
            }
        }

        TreeNode rightWalk = root;
        while (rightWalk.right != null) {
            if (rightWalk.right.val > high) {
                rightWalk.right = rightWalk.right.left;
            } else {
                rightWalk = rightWalk.right;
            }
        }
        return root;
    }

    /**
     * Helper: Deep-copy a BST so non-destructive iterative/recursive comparisons run safely.
     */
    public TreeNode cloneTree(TreeNode node) {
        if (node == null) return null;
        TreeNode copy = new TreeNode(node.val);
        copy.left = cloneTree(node.left);
        copy.right = cloneTree(node.right);
        return copy;
    }

    /**
     * Helper: Verify every remaining node falls inside [low, high] and count retained nodes.
     */
    public int verifyAndCountRange(TreeNode root, int low, int high) {
        if (root == null) return 0;
        if (root.val < low || root.val > high) {
            throw new IllegalStateException("Out-of-bounds node: " + root.val);
        }
        return 1 + verifyAndCountRange(root.left, low, high)
                + verifyAndCountRange(root.right, low, high);
    }

    public static void main(String[] args) {
        BST_P4_TrimABST solver = new BST_P4_TrimABST();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(0);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);
        root.left.right.left = new TreeNode(1);

        TreeNode t1 = solver.trimBST(solver.cloneTree(root), 1, 3);
        TreeNode t2 = solver.trimBSTIterative(solver.cloneTree(root), 1, 3);
        System.out.println("Recursive Retained Count [1..3]: "
                + solver.verifyAndCountRange(t1, 1, 3));
        System.out.println("Iterative Retained Count [1..3]: "
                + solver.verifyAndCountRange(t2, 1, 3));
    }
}
