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

    /**
     * Approach 1: Top-Down Range Recursion with Cartesian Subtree Memoization.
     * Caches generated immutable structural lists keyed by (start, end).
     */
    public List<TreeNode> generateTrees(int n) {
        if (n <= 0) return new ArrayList<>();
        @SuppressWarnings("unchecked")
        List<TreeNode>[][] memo = new List[n + 2][n + 2];
        return buildRangeMemo(1, n, memo);
    }

    private List<TreeNode> buildRangeMemo(int start, int end, List<TreeNode>[][] memo) {
        if (start > end) {
            return Collections.singletonList(null);
        }
        if (memo[start][end] != null) {
            return memo[start][end];
        }
        List<TreeNode> trees = new ArrayList<>();
        for (int rootVal = start; rootVal <= end; rootVal++) {
            List<TreeNode> leftSubtrees = buildRangeMemo(start, rootVal - 1, memo);
            List<TreeNode> rightSubtrees = buildRangeMemo(rootVal + 1, end, memo);
            for (TreeNode left : leftSubtrees) {
                for (TreeNode right : rightSubtrees) {
                    TreeNode root = new TreeNode(rootVal);
                    root.left = left;
                    root.right = right;
                    trees.add(root);
                }
            }
        }
        memo[start][end] = trees;
        return trees;
    }
}
