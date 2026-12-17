package TreeDP_P1_HouseRobberIII;

import java.util.*;

/**
 * LeetCode 337: House Robber III
 * Return the maximum amount of money that can be robbed in a binary tree
 * without robbing two directly connected parent-child nodes.
 */
public class TreeDP_P1_HouseRobberIII {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int rob(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return root.val;
        return 0;
    }
}
