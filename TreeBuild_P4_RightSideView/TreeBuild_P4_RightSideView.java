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

    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) return view;
        return view;
    }
}
