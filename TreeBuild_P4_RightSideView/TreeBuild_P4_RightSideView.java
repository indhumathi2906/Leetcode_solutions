package TreeBuild_P4_RightSideView;

import java.util.*;

/**
 * LeetCode 199: Binary Tree Right Side View
 * Return the node values visible when viewing the binary tree from its right side,
 * ordered top to bottom.
 */
public class TreeBuild_P4_RightSideView {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Right-First Preorder DFS (`Root -> Right -> Left`).
     * The very first node visited at any `depth == view.size()` is the rightmost node at that depth.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        dfsRightFirst(root, 0, view);
        return view;
    }

    private void dfsRightFirst(TreeNode node, int depth, List<Integer> view) {
        if (node == null) return;
        if (depth == view.size()) {
            view.add(node.val);
        }
        dfsRightFirst(node.right, depth + 1, view);
        dfsRightFirst(node.left, depth + 1, view);
    }
}
