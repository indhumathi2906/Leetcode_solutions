package TreeBuild_P5_RecoverBST;

import java.util.*;

/**
 * LeetCode 99: Recover Binary Search Tree
 * Two nodes of a BST are swapped by mistake. Restore the BST in-place
 * without changing its structure.
 */
public class TreeBuild_P5_RecoverBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Morris Inorder Traversal (True O(1) Auxiliary Space).
     * Detects 1 adjacent inversion OR 2 separated inversions in sorted inorder stream.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public void recoverTree(TreeNode root) {
        TreeNode first = null;
        TreeNode second = null;
        TreeNode prev = null;
        TreeNode curr = root;

        while (curr != null) {
            if (curr.left == null) {
                if (prev != null && prev.val > curr.val) {
                    // Record `prev` only on first inversion, and update `second` on every inversion
                    if (first == null) first = prev;
                    second = curr;
                }
                prev = curr;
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
                    // Sever temporary Morris thread before processing `curr` so tree structure remains intact
                    pred.right = null;
                    if (prev != null && prev.val > curr.val) {
                        if (first == null) first = prev;
                        second = curr;
                    }
                    prev = curr;
                    curr = curr.right;
                }
            }
        }

        if (first != null && second != null) {
            int tmp = first.val;
            first.val = second.val;
            second.val = tmp;
        }
    }

    /**
     * Approach 2: Iterative Inorder Stack Swap Recovery (Does Not Temporarily Mutate Tree Links).
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public void recoverTreeIterative(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        TreeNode prev = null, first = null, second = null;

        while (curr != null || !stack.isEmpty()) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if (prev != null && prev.val > curr.val) {
                if (first == null) first = prev;
                second = curr;
            }
            prev = curr;
            curr = curr.right;
        }

        if (first != null && second != null) {
            int tmp = first.val;
            first.val = second.val;
            second.val = tmp;
        }
    }

    /**
     * Approach 3: Recursive Inorder Recovery Using 3-Element State Holder.
     */
    public void recoverTreeRecursive(TreeNode root) {
        TreeNode[] refs = new TreeNode[3]; // [prev, first, second]
        inorderRecover(root, refs);
        if (refs[1] != null && refs[2] != null) {
            int tmp = refs[1].val;
            refs[1].val = refs[2].val;
            refs[2].val = tmp;
        }
    }

    private void inorderRecover(TreeNode node, TreeNode[] refs) {
        if (node == null) return;
        inorderRecover(node.left, refs);
        if (refs[0] != null && refs[0].val > node.val) {
            if (refs[1] == null) refs[1] = refs[0];
            refs[2] = node;
        }
        refs[0] = node;
        inorderRecover(node.right, refs);
    }

    /**
     * Helper: Check whether the tree satisfies strict BST ordering after recovery.
     */
    public boolean isValidBST(TreeNode root) {
        return checkBounds(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean checkBounds(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return checkBounds(node.left, min, node.val) && checkBounds(node.right, node.val, max);
    }

    private static TreeNode swappedBstSample() {
        TreeNode r = new TreeNode(3);
        r.left = new TreeNode(1);
        r.right = new TreeNode(4);
        r.right.left = new TreeNode(2);
        return r;
    }

    public static void main(String[] args) {
        TreeBuild_P5_RecoverBST solver = new TreeBuild_P5_RecoverBST();
        TreeNode morris = swappedBstSample();
        TreeNode iter = swappedBstSample();
        TreeNode rec = swappedBstSample();
        System.out.println("Initially Valid BST: " + solver.isValidBST(morris));
        solver.recoverTree(morris);
        solver.recoverTreeIterative(iter);
        solver.recoverTreeRecursive(rec);
        System.out.println("Morris Valid=" + solver.isValidBST(morris)
                + ", Iterative Valid=" + solver.isValidBST(iter)
                + ", Recursive Valid=" + solver.isValidBST(rec));
    }
}
