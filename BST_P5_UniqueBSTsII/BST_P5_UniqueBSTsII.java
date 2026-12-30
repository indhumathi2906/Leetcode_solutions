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

    /**
     * Approach 2: Bottom-Up DP with Offset Cloning (`cloneWithOffset`).
     * Reuses structural solutions of size `1..j` shifted by `+ rootVal` for right subtrees.
     */
    public List<TreeNode> generateTreesDP(int n) {
        if (n <= 0) return new ArrayList<>();
        @SuppressWarnings("unchecked")
        List<TreeNode>[] dp = new List[n + 1];
        dp[0] = Collections.singletonList(null);

        for (int len = 1; len <= n; len++) {
            dp[len] = new ArrayList<>();
            for (int rootVal = 1; rootVal <= len; rootVal++) {
                int leftLen = rootVal - 1;
                int rightLen = len - rootVal;
                for (TreeNode left : dp[leftLen]) {
                    for (TreeNode rightTemplate : dp[rightLen]) {
                        TreeNode root = new TreeNode(rootVal);
                        root.left = left;
                        // Right subtree of rootVal has values [rootVal+1 .. len], isomorphic to dp[len - rootVal] + rootVal
                        root.right = cloneWithOffset(rightTemplate, rootVal);
                        dp[len].add(root);
                    }
                }
            }
        }
        return dp[n];
    }

    private TreeNode cloneWithOffset(TreeNode node, int offset) {
        if (node == null) return null;
        TreeNode copy = new TreeNode(node.val + offset);
        copy.left = cloneWithOffset(node.left, offset);
        copy.right = cloneWithOffset(node.right, offset);
        return copy;
    }

    /**
     * Approach 3: Count Total Unique BSTs (Nth Catalan Number - LeetCode 96).
     * Time Complexity: O(N^2) DP or O(N) via Binomial Formula C(2N, N) / (N + 1).
     */
    public int numTreesCatalan(int n) {
        if (n <= 0) return 0;
        long catalan = 1;
        for (int i = 0; i < n; i++) {
            // Iterative recurrence C_{i+1} = C_i * 2(2i + 1) / (i + 2) computes exact Nth Catalan in O(N)
            catalan = catalan * 2 * (2L * i + 1) / (i + 2);
        }
        return (int) catalan;
    }

    /**
     * Helper: Serialize any BST in preorder ("1(#,2(#,#))") to verify structural uniqueness.
     */
    public String preorderSignature(TreeNode node) {
        if (node == null) return "#";
        return node.val + "(" + preorderSignature(node.left)
                + "," + preorderSignature(node.right) + ")";
    }

    public static void main(String[] args) {
        BST_P5_UniqueBSTsII solver = new BST_P5_UniqueBSTsII();
        List<TreeNode> memoTrees = solver.generateTrees(3);
        List<TreeNode> dpTrees = solver.generateTreesDP(3);
        System.out.println("Memo Unique BSTs (n=3): " + memoTrees.size()
                + ", Bottom-Up DP: " + dpTrees.size()
                + ", Catalan(3): " + solver.numTreesCatalan(3));
        for (TreeNode t : memoTrees) {
            System.out.println("  " + solver.preorderSignature(t));
        }
    }
}
