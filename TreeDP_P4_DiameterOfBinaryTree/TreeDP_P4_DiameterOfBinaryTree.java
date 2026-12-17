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

    /**
     * Approach 1: Bottom-Up Height + Global Max Diameter Update.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;
        int[] maxDiameter = {0};
        height(root, maxDiameter);
        return maxDiameter[0];
    }

    private int height(TreeNode node, int[] maxDiameter) {
        if (node == null) return 0;
        int lh = height(node.left, maxDiameter);
        int rh = height(node.right, maxDiameter);
        // Path turning at `node` uses lh left edges plus rh right edges
        maxDiameter[0] = Math.max(maxDiameter[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }

    /**
     * Approach 2: Pure Functional Pair DP Returning {height, bestDiameter} without Shared State.
     */
    public int diameterPureDP(TreeNode root) {
        return dfsPure(root)[1];
    }

    private int[] dfsPure(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] l = dfsPure(node.left);
        int[] r = dfsPure(node.right);
        int height = 1 + Math.max(l[0], r[0]);
        // Compare spanning path through `node` against best internal subtree diameters
        int diameter = Math.max(l[0] + r[0], Math.max(l[1], r[1]));
        return new int[]{height, diameter};
    }

    /**
     * Approach 3: Iterative Post-Order Stack with Height Map.
     */
    public int diameterIterative(TreeNode root) {
        if (root == null) return 0;
        Map<TreeNode, Integer> hMap = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root, last = null;
        int best = 0;

        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            TreeNode peek = stack.peek();
            if (peek.right != null && last != peek.right) {
                cur = peek.right;
            } else {
                stack.pop();
                int lh = hMap.getOrDefault(peek.left, 0);
                int rh = hMap.getOrDefault(peek.right, 0);
                best = Math.max(best, lh + rh);
                hMap.put(peek, 1 + Math.max(lh, rh));
                last = peek;
            }
        }
        return best;
    }

    /**
     * Helper: Find tree height (max edges to leaf) for quick bounds checking.
     */
    public int maxDepthEdges(TreeNode root) {
        if (root == null) return -1;
        return 1 + Math.max(maxDepthEdges(root.left), maxDepthEdges(root.right));
    }

    public static void main(String[] args) {
        TreeDP_P4_DiameterOfBinaryTree solver = new TreeDP_P4_DiameterOfBinaryTree();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        System.out.println("Post-Order Diameter: " + solver.diameterOfBinaryTree(root));
        System.out.println("Pure Pair DP Diameter: " + solver.diameterPureDP(root));
        System.out.println("Iterative Diameter: " + solver.diameterIterative(root));
        System.out.println("Max Depth (edges): " + solver.maxDepthEdges(root));
    }
}
