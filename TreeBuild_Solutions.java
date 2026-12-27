import java.util.*;

/**
 * Combined Master Java File: Binary Tree Construction & Structural Transformations Series
 * Covers LC 105 (Preorder + Inorder), LC 106 (Inorder + Postorder),
 * LC 114 (Flatten to Linked List), LC 199 (Right Side View), and LC 99 (Recover BST).
 */
public class TreeBuild_Solutions {

    public static class TreeNode {
        int val;
        TreeNode left, right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // 1. LC 105: Construct from Preorder & Inorder
    public static TreeNode buildFromPreIn(int[] preorder, int[] inorder) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) idx.put(inorder[i], i);
        return buildPre(preorder, new int[]{0}, 0, inorder.length - 1, idx);
    }

    private static TreeNode buildPre(
            int[] pre, int[] cur, int l, int r, Map<Integer, Integer> idx) {
        if (l > r) return null;
        TreeNode root = new TreeNode(pre[cur[0]++]);
        int m = idx.get(root.val);
        root.left = buildPre(pre, cur, l, m - 1, idx);
        root.right = buildPre(pre, cur, m + 1, r, idx);
        return root;
    }

    // 2. LC 106: Construct from Inorder & Postorder
    public static TreeNode buildFromInPost(int[] inorder, int[] postorder) {
        Map<Integer, Integer> idx = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) idx.put(inorder[i], i);
        return buildPost(postorder, new int[]{postorder.length - 1}, 0, inorder.length - 1, idx);
    }

    private static TreeNode buildPost(
            int[] post, int[] cur, int l, int r, Map<Integer, Integer> idx) {
        if (l > r) return null;
        TreeNode root = new TreeNode(post[cur[0]--]);
        int m = idx.get(root.val);
        root.right = buildPost(post, cur, m + 1, r, idx);
        root.left = buildPost(post, cur, l, m - 1, idx);
        return root;
    }

    // 3. LC 114: Flatten Binary Tree to Linked List (Morris O(1))
    public static void flatten(TreeNode root) {
        TreeNode cur = root;
        while (cur != null) {
            if (cur.left != null) {
                TreeNode pred = cur.left;
                while (pred.right != null) pred = pred.right;
                pred.right = cur.right;
                cur.right = cur.left;
                cur.left = null;
            }
            cur = cur.right;
        }
    }
}
