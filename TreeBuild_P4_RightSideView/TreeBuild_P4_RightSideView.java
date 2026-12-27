package TreeBuild_P4_RightSideView;

import java.util.*;

/**
 * LeetCode 199: Binary Tree Right Side View
 * Return the node values visible when viewing the binary tree from its right side,
 * ordered top to bottom.
 */
public class TreeBuild_P4_RightSideView {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: Right-First Preorder DFS (`Root -> Right -> Left`).
     * The very first node visited at any `depth == view.size()` is the rightmost node at that depth.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        dfsRightFirst(root, 0, view);
        return view;
    }

    private void dfsRightFirst(TreeNode node, int depth, List<Integer> view) {
        if (node == null) return;
        // Right-first traversal ensures first arrival at a brand-new depth is rightmost
        if (depth == view.size()) {
            view.add(node.val);
        }
        dfsRightFirst(node.right, depth + 1, view);
        dfsRightFirst(node.left, depth + 1, view);
    }

    /**
     * Approach 2: Level-Order BFS Capturing Final Element per Level.
     * Time Complexity: O(N), Space Complexity: O(W) where W is max tree width.
     */
    public List<Integer> rightSideViewBFS(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) return view;

        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode cur = queue.poll();
                // Left-to-right level sweep guarantees the last polled node is the level's right edge
                if (i == size - 1) {
                    view.add(cur.val);
                }
                if (cur.left != null) queue.offer(cur.left);
                if (cur.right != null) queue.offer(cur.right);
            }
        }
        return view;
    }

    /**
     * Approach 3: Iterative Right-First Stack Search Tracking `(node, depth)`.
     */
    public List<Integer> rightSideViewIterative(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        if (root == null) return view;

        Deque<TreeNode> nodeStack = new ArrayDeque<>();
        Deque<Integer> depthStack = new ArrayDeque<>();
        nodeStack.push(root);
        depthStack.push(0);

        while (!nodeStack.isEmpty()) {
            TreeNode node = nodeStack.pop();
            int depth = depthStack.pop();
            if (depth == view.size()) {
                view.add(node.val);
            }
            if (node.left != null) {
                nodeStack.push(node.left);
                depthStack.push(depth + 1);
            }
            if (node.right != null) {
                nodeStack.push(node.right);
                depthStack.push(depth + 1);
            }
        }
        return view;
    }

    /**
     * Helper: Compute symmetrical Left Side View (first element per depth via Root->Left->Right).
     */
    public List<Integer> leftSideView(TreeNode root) {
        List<Integer> view = new ArrayList<>();
        dfsLeftFirst(root, 0, view);
        return view;
    }

    private void dfsLeftFirst(TreeNode node, int depth, List<Integer> view) {
        if (node == null) return;
        if (depth == view.size()) view.add(node.val);
        dfsLeftFirst(node.left, depth + 1, view);
        dfsLeftFirst(node.right, depth + 1, view);
    }

    public static void main(String[] args) {
        TreeBuild_P4_RightSideView solver = new TreeBuild_P4_RightSideView();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(5);
        root.left.right.left = new TreeNode(7);
        root.right.right = new TreeNode(4);
        System.out.println("Right-First DFS: " + solver.rightSideView(root));
        System.out.println("Level-Order BFS: " + solver.rightSideViewBFS(root));
        System.out.println("Iterative DFS: " + solver.rightSideViewIterative(root));
        System.out.println("Left Side View: " + solver.leftSideView(root));
    }
}
