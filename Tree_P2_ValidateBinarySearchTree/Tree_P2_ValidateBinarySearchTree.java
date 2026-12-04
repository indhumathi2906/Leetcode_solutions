package Tree_P2_ValidateBinarySearchTree;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 98: Validate Binary Search Tree
 *
 * Given the root of a binary tree, determine if it is a valid binary search tree (BST).
 * Every left subtree node must be strictly less and every right subtree node strictly greater.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(H) where H is tree height
 */
public class Tree_P2_ValidateBinarySearchTree {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public boolean isValidBST(TreeNode root) {
        if (root == null) return true;
        return isValidBSTBounds(root);
    }

    // Approach 1: Use 64-bit long bounds so Integer.MIN_VALUE and Integer.MAX_VALUE nodes pass cleanly
    public boolean isValidBSTBounds(TreeNode root) {
        return validateBounds(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validateBounds(TreeNode node, long minVal, long maxVal) {
        if (node == null) return true;
        if (node.val <= minVal || node.val >= maxVal) return false;
        return validateBounds(node.left, minVal, node.val)
                && validateBounds(node.right, node.val, maxVal);
    }

    // Approach 2: Inorder traversal of a valid BST produces strictly increasing values
    public boolean isValidBSTInorderIterative(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        Integer prev = null;

        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if (prev != null && curr.val <= prev) {
                return false;
            }
            prev = curr.val;
            curr = curr.right;
        }
        return true;
    }

    // Approach 3: Morris traversal completes full pass to restore all temporary threads before returning
    public boolean isValidBSTMorris(TreeNode root) {
        TreeNode curr = root;
        Integer prev = null;
        boolean valid = true;

        while (curr != null) {
            if (curr.left == null) {
                if (prev != null && curr.val <= prev) valid = false;
                prev = curr.val;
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
                    if (prev != null && curr.val <= prev) valid = false;
                    prev = curr.val;
                    curr = curr.right;
                }
            }
        }
        return valid;
    }

    public static void main(String[] args) {
        Tree_P2_ValidateBinarySearchTree solver = new Tree_P2_ValidateBinarySearchTree();
        TreeNode validTree = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        TreeNode invalidTree = new TreeNode(5,
                new TreeNode(1),
                new TreeNode(4, new TreeNode(3), new TreeNode(6)));
        TreeNode edgeMin = new TreeNode(Integer.MIN_VALUE, null, new TreeNode(Integer.MAX_VALUE));

        System.out.println("Test 1 Valid Bounds:   " + solver.isValidBSTBounds(validTree));
        System.out.println("Test 2 Invalid Stack:  " + solver.isValidBSTInorderIterative(invalidTree));
        System.out.println("Test 3 Valid Morris:   " + solver.isValidBSTMorris(validTree));
        System.out.println("Test 4 Extreme Bounds: " + solver.isValidBST(edgeMin));
    }
}
