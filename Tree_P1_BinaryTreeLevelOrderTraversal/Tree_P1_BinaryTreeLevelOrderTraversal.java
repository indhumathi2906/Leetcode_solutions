package Tree_P1_BinaryTreeLevelOrderTraversal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 102: Binary Tree Level Order Traversal
 *
 * Given the root of a binary tree, return the level order traversal of its nodes' values
 * (i.e., from left to right, level by level).
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class Tree_P1_BinaryTreeLevelOrderTraversal {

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

    public List<List<Integer>> levelOrder(TreeNode root) {
        if (root == null) {
            return new ArrayList<>();
        }
        return levelOrderBFS(root);
    }

    // Approach 1: Snapshot queue.size() per iteration so each loop processes one tree depth
    public List<List<Integer>> levelOrderBFS(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>(levelSize);
            for (int i = 0; i < levelSize; i++) {
                TreeNode curr = queue.poll();
                level.add(curr.val);
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }
            result.add(level);
        }
        return result;
    }

    // Approach 2: Preorder DFS routes each node directly into result.get(depth)
    public List<List<Integer>> levelOrderDFS(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        dfs(root, 0, result);
        return result;
    }

    private void dfs(TreeNode node, int depth, List<List<Integer>> result) {
        if (node == null) return;
        if (depth == result.size()) {
            result.add(new ArrayList<>());
        }
        result.get(depth).add(node.val);
        dfs(node.left, depth + 1, result);
        dfs(node.right, depth + 1, result);
    }

    public List<List<Integer>> levelOrderBottomUp(TreeNode root) {
        List<List<Integer>> result = levelOrderBFS(root);
        Collections.reverse(result);
        return result;
    }

    public static void main(String[] args) {
        Tree_P1_BinaryTreeLevelOrderTraversal solver = new Tree_P1_BinaryTreeLevelOrderTraversal();
        TreeNode root = new TreeNode(3,
                new TreeNode(9),
                new TreeNode(20, new TreeNode(15), new TreeNode(7)));

        System.out.println("Test 1 BFS:       " + solver.levelOrderBFS(root));
        System.out.println("Test 1 DFS:       " + solver.levelOrderDFS(root));
        System.out.println("Test 1 Bottom-Up: " + solver.levelOrderBottomUp(root));
        System.out.println("Test 2 Null:      " + solver.levelOrder(null));
    }
}
