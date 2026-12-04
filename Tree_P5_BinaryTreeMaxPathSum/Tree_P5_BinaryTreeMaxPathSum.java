package Tree_P5_BinaryTreeMaxPathSum;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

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

    private static class PathResult {
        final int maxDownward;
        final int maxSubtreePath;

        PathResult(int maxDownward, int maxSubtreePath) {
            this.maxDownward = maxDownward;
            this.maxSubtreePath = maxSubtreePath;
        }
    }

    public int maxPathSum(TreeNode root) {
        if (root == null) return 0;
        return maxPathSumPostOrder(root);
    }

    // Approach 1: Clamp negative child contributions to 0 while tracking split-arch paths globally
    public int maxPathSumPostOrder(TreeNode root) {
        int[] globalMax = new int[]{Integer.MIN_VALUE};
        maxGain(root, globalMax);
        return globalMax[0];
    }

    private int maxGain(TreeNode node, int[] globalMax) {
        if (node == null) return 0;
        int leftGain = Math.max(0, maxGain(node.left, globalMax));
        int rightGain = Math.max(0, maxGain(node.right, globalMax));

        // Arch path turns at current node and cannot extend upward to parent
        int archSum = node.val + leftGain + rightGain;
        globalMax[0] = Math.max(globalMax[0], archSum);

        // Return single-branch gain available for parent path extension
        return node.val + Math.max(leftGain, rightGain);
    }

    // Approach 2: Side-effect-free DP returning both single-branch and best-subtree sums
    public int maxPathSumPure(TreeNode root) {
        if (root == null) return 0;
        return solvePure(root).maxSubtreePath;
    }

    private PathResult solvePure(TreeNode node) {
        if (node == null) {
            return new PathResult(0, Integer.MIN_VALUE);
        }
        PathResult left = solvePure(node.left);
        PathResult right = solvePure(node.right);

        int bestLeft = Math.max(0, left.maxDownward);
        int bestRight = Math.max(0, right.maxDownward);

        int maxDownward = node.val + Math.max(bestLeft, bestRight);
        int arch = node.val + bestLeft + bestRight;
        int maxSubtreePath = Math.max(arch, Math.max(left.maxSubtreePath, right.maxSubtreePath));

        return new PathResult(maxDownward, maxSubtreePath);
    }

    // Approach 3: Iterative post-order stack avoids recursion limit on skewed trees
    public int maxPathSumIterative(TreeNode root) {
        if (root == null) return 0;
        Map<TreeNode, Integer> gainMap = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        TreeNode lastVisited = null;
        int best = Integer.MIN_VALUE;

        while (curr != null || !stack.isEmpty()) {
            if (curr != null) {
                stack.push(curr);
                curr = curr.left;
            } else {
                TreeNode peek = stack.peek();
                if (peek.right != null && lastVisited != peek.right) {
                    curr = peek.right;
                } else {
                    stack.pop();
                    int leftGain = Math.max(0, gainMap.getOrDefault(peek.left, 0));
                    int rightGain = Math.max(0, gainMap.getOrDefault(peek.right, 0));
                    best = Math.max(best, peek.val + leftGain + rightGain);
                    gainMap.put(peek, peek.val + Math.max(leftGain, rightGain));
                    lastVisited = peek;
                }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Tree_P5_BinaryTreeMaxPathSum solver = new Tree_P5_BinaryTreeMaxPathSum();
        TreeNode root1 = new TreeNode(-10,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        TreeNode root2 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode allNeg = new TreeNode(-3);

        System.out.println("Test 1 PostOrder: " + solver.maxPathSumPostOrder(root1));
        System.out.println("Test 1 Pure:      " + solver.maxPathSumPure(root1));
        System.out.println("Test 1 Iterative: " + solver.maxPathSumIterative(root1));
        System.out.println("Test 2 Positive:  " + solver.maxPathSum(root2));
        System.out.println("Test 3 Negative:  " + solver.maxPathSum(allNeg));
    }
}
