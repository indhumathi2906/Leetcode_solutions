package TreeBuild_P3_FlattenBinaryTreeToList;

import java.util.*;

/**
 * LeetCode 114: Flatten Binary Tree to Linked List
 * Flatten a binary tree in-place into a right-skewed preorder linked list (left pointers null).
 */
public class TreeBuild_P3_FlattenBinaryTreeToList {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Morris-Style O(1) Space In-Place Predecessor Rewiring.
     * Links rightmost node of `curr.left` to `curr.right`, then promotes `curr.left` to `curr.right`.
     * Time Complexity: O(N), Space Complexity: O(1).
     */
    public void flatten(TreeNode root) {
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left != null) {
                TreeNode predecessor = curr.left;
                while (predecessor.right != null) {
                    predecessor = predecessor.right;
                }
                // Attach original right subtree onto tail of left subtree before shifting left -> right
                predecessor.right = curr.right;
                curr.right = curr.left;
                curr.left = null;
            }
            curr = curr.right;
        }
    }

    /**
     * Approach 2: Reverse Post-Order Recursion (Right -> Left -> Root).
     * Builds the flattened chain from tail to head cleanly via `prev[0]`.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public void flattenReversePostOrder(TreeNode root) {
        flattenRec(root, new TreeNode[]{null});
    }

    private void flattenRec(TreeNode node, TreeNode[] nextHead) {
        if (node == null) return;
        flattenRec(node.right, nextHead);
        flattenRec(node.left, nextHead);
        node.right = nextHead[0];
        node.left = null;
        nextHead[0] = node;
    }

    /**
     * Approach 3: Iterative Preorder Stack Linker.
     */
    public void flattenIterativeStack(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode curr = stack.pop();
            // Push right child first so left child sits on top as immediate preorder successor
            if (curr.right != null) stack.push(curr.right);
            if (curr.left != null) stack.push(curr.left);
            if (!stack.isEmpty()) {
                curr.right = stack.peek();
            }
            curr.left = null;
        }
    }

    /**
     * Helper: Traverse flattened right-skewed chain and verify all left pointers are null.
     */
    public List<Integer> verifyFlattenedChain(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left != null) {
                throw new IllegalStateException("Non-null left child at value " + cur.val);
            }
            values.add(cur.val);
            cur = cur.right;
        }
        return values;
    }

    private static TreeNode buildSample() {
        TreeNode r = new TreeNode(1);
        r.left = new TreeNode(2);
        r.right = new TreeNode(5);
        r.left.left = new TreeNode(3);
        r.left.right = new TreeNode(4);
        r.right.right = new TreeNode(6);
        return r;
    }

    public static void main(String[] args) {
        TreeBuild_P3_FlattenBinaryTreeToList solver =
                new TreeBuild_P3_FlattenBinaryTreeToList();
        TreeNode a = buildSample();
        TreeNode b = buildSample();
        TreeNode c = buildSample();
        solver.flatten(a);
        solver.flattenReversePostOrder(b);
        solver.flattenIterativeStack(c);
        System.out.println("Morris O(1): " + solver.verifyFlattenedChain(a));
        System.out.println("Reverse Post-Order: " + solver.verifyFlattenedChain(b));
        System.out.println("Iterative Stack: " + solver.verifyFlattenedChain(c));
    }
}
