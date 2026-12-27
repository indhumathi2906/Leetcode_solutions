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
        root.left = buildSubtree(preorder, preCursor, inLeft, mid - 1, inorderIdx);
        root.right = buildSubtree(preorder, preCursor, mid + 1, inRight, inorderIdx);
        return root;
    }
}
