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

    /**
     * Approach 1: Bottom-Up Post-Order Pair DP.
     * Pair[0] = max gain skipping node; Pair[1] = max gain robbing node.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public int rob(TreeNode root) {
        int[] state = dfsPair(root);
        return Math.max(state[0], state[1]);
    }

    private int[] dfsPair(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] left = dfsPair(node.left);
        int[] right = dfsPair(node.right);

        int skipNode = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        int robNode = node.val + left[0] + right[0];
        return new int[]{skipNode, robNode};
    }
}
