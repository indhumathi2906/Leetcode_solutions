package Tree_P5_BinaryTreeMaxPathSum;

/**
 * LeetCode 124: Binary Tree Maximum Path Sum
 *
 * Given the root of a non-empty binary tree, return the maximum path sum of any non-empty path.
 * A path does not need to pass through the root and cannot revisit nodes.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(H) recursion stack
 */
public class Tree_P5_BinaryTreeMaxPathSum {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) {
            this.val = val;
        }

        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    public int maxPathSum(TreeNode root) {
        if (root == null) return 0;
        return maxPathSumPostOrder(root);
    }

    public int maxPathSumPostOrder(TreeNode root) {
        int[] globalMax = new int[]{Integer.MIN_VALUE};
        maxGain(root, globalMax);
        return globalMax[0];
    }

    private int maxGain(TreeNode node, int[] globalMax) {
        if (node == null) return 0;
        int leftGain = Math.max(0, maxGain(node.left, globalMax));
        int rightGain = Math.max(0, maxGain(node.right, globalMax));

        int archSum = node.val + leftGain + rightGain;
        globalMax[0] = Math.max(globalMax[0], archSum);

        return node.val + Math.max(leftGain, rightGain);
    }
}
