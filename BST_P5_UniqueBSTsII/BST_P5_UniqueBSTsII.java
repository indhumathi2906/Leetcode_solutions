package BST_P5_UniqueBSTsII;

import java.util.*;

/**
 * LeetCode 95: Unique Binary Search Trees II
 * Generate all structurally unique BSTs storing values 1..n.
 */
public class BST_P5_UniqueBSTsII {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public List<TreeNode> generateTrees(int n) {
        if (n <= 0) return new ArrayList<>();
        return buildRange(1, n);
    }

    private List<TreeNode> buildRange(int start, int end) {
        List<TreeNode> list = new ArrayList<>();
        if (start > end) {
            list.add(null);
        }
        return list;
    }
}
