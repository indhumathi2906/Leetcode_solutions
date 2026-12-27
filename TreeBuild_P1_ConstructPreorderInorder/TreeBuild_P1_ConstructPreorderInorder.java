package TreeBuild_P1_ConstructPreorderInorder;

import java.util.*;

/**
 * LeetCode 105: Construct Binary Tree from Preorder and Inorder Traversal
 * Reconstruct a unique binary tree from preorder and inorder arrays with distinct values.
 */
public class TreeBuild_P1_ConstructPreorderInorder {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: O(N) HashMap Value->Index Lookup + Preorder Cursor Builder.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length == 0
                || preorder.length != inorder.length) {
            return null;
        }
        Map<Integer, Integer> inorderIdx = new HashMap<>(inorder.length * 2);
        for (int i = 0; i < inorder.length; i++) {
            inorderIdx.put(inorder[i], i);
        }
        int[] preCursor = {0};
        return buildSubtree(preorder, preCursor, 0, inorder.length - 1, inorderIdx);
    }

    private TreeNode buildSubtree(
            int[] preorder,
            int[] preCursor,
            int inLeft,
            int inRight,
            Map<Integer, Integer> inorderIdx) {
        if (inLeft > inRight) return null;
        int rootVal = preorder[preCursor[0]++];
        TreeNode root = new TreeNode(rootVal);
        int mid = inorderIdx.get(rootVal);
        // Must construct left subtree before right so preorder cursor advances in pre-order
        root.left = buildSubtree(preorder, preCursor, inLeft, mid - 1, inorderIdx);
        root.right = buildSubtree(preorder, preCursor, mid + 1, inRight, inorderIdx);
        return root;
    }

    /**
     * Approach 2: Zero-Map O(N) Sentinel Stop-Boundary Recursion.
     * Eliminates HashMap overhead using `stopVal` from ancestor frame.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public TreeNode buildTreeNoMap(int[] preorder, int[] inorder) {
        if (preorder == null || inorder == null || preorder.length == 0) return null;
        int[] cursors = {0, 0}; // cursors[0] = preIdx, cursors[1] = inIdx
        return buildWithStop(preorder, inorder, cursors, Integer.MAX_VALUE);
    }

    private TreeNode buildWithStop(int[] pre, int[] in, int[] cursors, long stopVal) {
        if (cursors[0] >= pre.length || in[cursors[1]] == stopVal) {
            return null;
        }
        TreeNode root = new TreeNode(pre[cursors[0]++]);
        root.left = buildWithStop(pre, in, cursors, root.val);
        cursors[1]++;
        root.right = buildWithStop(pre, in, cursors, stopVal);
        return root;
    }

    /**
     * Approach 3: Iterative Monotonic Preorder Stack Builder.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public TreeNode buildTreeIterative(int[] preorder, int[] inorder) {
        if (preorder == null || preorder.length == 0) return null;
        TreeNode root = new TreeNode(preorder[0]);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        int inIdx = 0;

        for (int i = 1; i < preorder.length; i++) {
            TreeNode node = stack.peek();
            if (node.val != inorder[inIdx]) {
                node.left = new TreeNode(preorder[i]);
                stack.push(node.left);
            } else {
                // Pop finished left-chain ancestors until finding the exact parent branching right
                while (!stack.isEmpty() && stack.peek().val == inorder[inIdx]) {
                    node = stack.pop();
                    inIdx++;
                }
                node.right = new TreeNode(preorder[i]);
                stack.push(node.right);
            }
        }
        return root;
    }

    /**
     * Helper: Collect inorder traversal to verify reconstructed tree matches original input.
     */
    public List<Integer> collectInorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        inorderDfs(root, res);
        return res;
    }

    private void inorderDfs(TreeNode node, List<Integer> res) {
        if (node == null) return;
        inorderDfs(node.left, res);
        res.add(node.val);
        inorderDfs(node.right, res);
    }

    public static void main(String[] args) {
        TreeBuild_P1_ConstructPreorderInorder solver =
                new TreeBuild_P1_ConstructPreorderInorder();
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};
        TreeNode t1 = solver.buildTree(preorder, inorder);
        TreeNode t2 = solver.buildTreeNoMap(preorder, inorder);
        TreeNode t3 = solver.buildTreeIterative(preorder, inorder);
        System.out.println("HashMap Builder Inorder: " + solver.collectInorder(t1));
        System.out.println("No-Map Sentinel Inorder: " + solver.collectInorder(t2));
        System.out.println("Iterative Stack Inorder: " + solver.collectInorder(t3));
    }
}
