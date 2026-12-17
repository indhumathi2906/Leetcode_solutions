package TreeDP_P4_DiameterOfBinaryTree;

import java.util.*;

/**
 * LeetCode 543: Diameter of Binary Tree
 * Return the length (number of edges) of the longest path between any two nodes.
 */
public class TreeDP_P4_DiameterOfBinaryTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null || (root.left == null && root.right == null)) {
            return 0;
        }
        return 0;
    }
}
