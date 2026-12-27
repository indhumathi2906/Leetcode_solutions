package TreeBuild_P2_ConstructInorderPostorder;

import java.util.*;

/**
 * LeetCode 106: Construct Binary Tree from Inorder and Postorder Traversal
 * Reconstruct the unique binary tree from inorder and postorder arrays.
 */
public class TreeBuild_P2_ConstructInorderPostorder {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    /**
     * Approach 1: O(N) HashMap Lookup + Right-First Postorder Cursor Decrement.
     * Reading postorder backward yields Root -> Right -> Left, so build Right subtree first.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (inorder == null || postorder == null || inorder.length == 0
                || inorder.length != postorder.length) {
            return null;
        }
        Map<Integer, Integer> inorderIdx = new HashMap<>(inorder.length * 2);
        for (int i = 0; i < inorder.length; i++) {
            inorderIdx.put(inorder[i], i);
        }
        int[] postCursor = {postorder.length - 1};
        return build(postorder, postCursor, 0, inorder.length - 1, inorderIdx);
    }

    private TreeNode build(
            int[] postorder,
            int[] postCursor,
            int inLeft,
            int inRight,
            Map<Integer, Integer> inorderIdx) {
        if (inLeft > inRight) return null;
        int rootVal = postorder[postCursor[0]--];
        TreeNode root = new TreeNode(rootVal);
        int mid = inorderIdx.get(rootVal);
        // Postorder reversed visits Root -> Right -> Left, so right child must be built before left
        root.right = build(postorder, postCursor, mid + 1, inRight, inorderIdx);
        root.left = build(postorder, postCursor, inLeft, mid - 1, inorderIdx);
        return root;
    }

    /**
     * Approach 2: Zero-Map Reverse Sentinel Stop-Boundary Recursion.
     * Walks both postorder and inorder from the right end with O(H) auxiliary space.
     */
    public TreeNode buildTreeNoMap(int[] inorder, int[] postorder) {
        if (inorder == null || inorder.length == 0) return null;
        int[] cursors = {postorder.length - 1, inorder.length - 1};
        return buildReverseStop(inorder, postorder, cursors, Integer.MAX_VALUE);
    }

    private TreeNode buildReverseStop(int[] in, int[] post, int[] cursors, long stopVal) {
        if (cursors[0] < 0 || in[cursors[1]] == stopVal) {
            return null;
        }
        TreeNode root = new TreeNode(post[cursors[0]--]);
        root.right = buildReverseStop(in, post, cursors, root.val);
        cursors[1]--;
        root.left = buildReverseStop(in, post, cursors, stopVal);
        return root;
    }

    /**
     * Approach 3: Iterative Mirror Stack Builder Scanning Right-to-Left.
     */
    public TreeNode buildTreeIterative(int[] inorder, int[] postorder) {
        if (postorder == null || postorder.length == 0) return null;
        int n = postorder.length;
        TreeNode root = new TreeNode(postorder[n - 1]);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        int inIdx = n - 1;

        for (int i = n - 2; i >= 0; i--) {
            TreeNode node = stack.peek();
            if (node.val != inorder[inIdx]) {
                node.right = new TreeNode(postorder[i]);
                stack.push(node.right);
            } else {
                // Unwind completed right-spine nodes until hitting the parent receiving a left child
                while (!stack.isEmpty() && stack.peek().val == inorder[inIdx]) {
                    node = stack.pop();
                    inIdx--;
                }
                node.left = new TreeNode(postorder[i]);
                stack.push(node.left);
            }
        }
        return root;
    }

    /**
     * Helper: Collect postorder list for exact roundtrip verification.
     */
    public List<Integer> collectPostorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        postDfs(root, res);
        return res;
    }

    private void postDfs(TreeNode node, List<Integer> res) {
        if (node == null) return;
        postDfs(node.left, res);
        postDfs(node.right, res);
        res.add(node.val);
    }

    public static void main(String[] args) {
        TreeBuild_P2_ConstructInorderPostorder solver =
                new TreeBuild_P2_ConstructInorderPostorder();
        int[] inorder = {9, 3, 15, 20, 7};
        int[] postorder = {9, 15, 7, 20, 3};
        TreeNode t1 = solver.buildTree(inorder, postorder);
        TreeNode t2 = solver.buildTreeNoMap(inorder, postorder);
        TreeNode t3 = solver.buildTreeIterative(inorder, postorder);
        System.out.println("HashMap Builder Postorder: " + solver.collectPostorder(t1));
        System.out.println("No-Map Sentinel Postorder: " + solver.collectPostorder(t2));
        System.out.println("Iterative Stack Postorder: " + solver.collectPostorder(t3));
    }
}
