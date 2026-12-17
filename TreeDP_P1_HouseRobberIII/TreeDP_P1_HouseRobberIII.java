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

        // Skipping node allows each child to independently pick its better state
        int skipNode = Math.max(left[0], left[1]) + Math.max(right[0], right[1]);
        // Robbing node forces both immediate children into their skipped states
        int robNode = node.val + left[0] + right[0];
        return new int[]{skipNode, robNode};
    }

    /**
     * Approach 2: Top-Down Subtree Memoization.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int robMemo(TreeNode root) {
        return robMemoHelper(root, new HashMap<>());
    }

    private int robMemoHelper(TreeNode node, Map<TreeNode, Integer> memo) {
        if (node == null) return 0;
        Integer cached = memo.get(node);
        if (cached != null) return cached;

        int take = node.val;
        if (node.left != null) {
            take += robMemoHelper(node.left.left, memo)
                    + robMemoHelper(node.left.right, memo);
        }
        if (node.right != null) {
            take += robMemoHelper(node.right.left, memo)
                    + robMemoHelper(node.right.right, memo);
        }
        int skip = robMemoHelper(node.left, memo) + robMemoHelper(node.right, memo);
        int best = Math.max(take, skip);
        memo.put(node, best);
        return best;
    }

    /**
     * Approach 3: Iterative Post-Order Stack DP (Zero Recursion Depth Risk).
     */
    public int robIterative(TreeNode root) {
        if (root == null) return 0;
        Map<TreeNode, int[]> dp = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode lastVisited = null;
        TreeNode cur = root;

        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            TreeNode peek = stack.peek();
            if (peek.right != null && lastVisited != peek.right) {
                cur = peek.right;
            } else {
                stack.pop();
                int[] l = dp.getOrDefault(peek.left, new int[]{0, 0});
                int[] r = dp.getOrDefault(peek.right, new int[]{0, 0});
                int skip = Math.max(l[0], l[1]) + Math.max(r[0], r[1]);
                int take = peek.val + l[0] + r[0];
                dp.put(peek, new int[]{skip, take});
                lastVisited = peek;
            }
        }
        int[] rootState = dp.get(root);
        return Math.max(rootState[0], rootState[1]);
    }

    /**
     * Helper: Count total tree nodes for complexity/sizing diagnostics.
     */
    public int countNodes(TreeNode root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public static void main(String[] args) {
        TreeDP_P1_HouseRobberIII solver = new TreeDP_P1_HouseRobberIII();
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(1);
        System.out.println("Pair DP Max Loot: " + solver.rob(root));
        System.out.println("Memo DP Max Loot: " + solver.robMemo(root));
        System.out.println("Iterative Post-Order Max Loot: " + solver.robIterative(root));
        System.out.println("Node count: " + solver.countNodes(root));
    }
}
