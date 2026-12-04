import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Combined Master File: Trees & BST Series (5 Classic Problems)
 * Covers Level Order Traversal, Validate BST, LCA, Serialize/Deserialize, and Max Path Sum.
 */
public class Trees_BST_Solutions {

    public static class TreeNode {
        public int val;
        public TreeNode left;
        public TreeNode right;

        public TreeNode(int val) { this.val = val; }
        public TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val; this.left = left; this.right = right;
        }
    }

    // 1. LeetCode 102: Binary Tree Level Order Traversal
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int size = queue.size();
            List<Integer> level = new ArrayList<>(size);
            for (int i = 0; i < size; i++) {
                TreeNode curr = queue.poll();
                level.add(curr.val);
                if (curr.left != null) queue.offer(curr.left);
                if (curr.right != null) queue.offer(curr.right);
            }
            res.add(level);
        }
        return res;
    }

    // 2. LeetCode 98: Validate Binary Search Tree
    public static boolean isValidBST(TreeNode root) {
        return validateBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validateBST(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return validateBST(node.left, min, node.val) && validateBST(node.right, node.val, max);
    }

    // 3. LeetCode 236: Lowest Common Ancestor
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) return root;
        return left != null ? left : right;
    }

    // 4. LeetCode 297: Serialize and Deserialize Binary Tree
    public static String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        buildPreorder(root, sb);
        return sb.toString();
    }

    private static void buildPreorder(TreeNode node, StringBuilder sb) {
        if (node == null) { sb.append("#,"); return; }
        sb.append(node.val).append(",");
        buildPreorder(node.left, sb);
        buildPreorder(node.right, sb);
    }

    public static TreeNode deserialize(String data) {
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(",")));
        return parsePreorder(tokens);
    }

    private static TreeNode parsePreorder(Queue<String> tokens) {
        String tok = tokens.poll();
        if (tok == null || tok.equals("#")) return null;
        TreeNode node = new TreeNode(Integer.parseInt(tok));
        node.left = parsePreorder(tokens);
        node.right = parsePreorder(tokens);
        return node;
    }

    // 5. LeetCode 124: Binary Tree Maximum Path Sum
    public static int maxPathSum(TreeNode root) {
        int[] best = new int[]{Integer.MIN_VALUE};
        maxGain(root, best);
        return best[0];
    }

    private static int maxGain(TreeNode node, int[] best) {
        if (node == null) return 0;
        int left = Math.max(0, maxGain(node.left, best));
        int right = Math.max(0, maxGain(node.right, best));
        best[0] = Math.max(best[0], node.val + left + right);
        return node.val + Math.max(left, right);
    }

    public static void main(String[] args) {
        TreeNode left = new TreeNode(2);
        TreeNode right = new TreeNode(6, new TreeNode(5), new TreeNode(7));
        TreeNode bst = new TreeNode(4, left, right);
        System.out.println("P1 Level Order:  " + levelOrder(bst));
        System.out.println("P2 Valid BST:    " + isValidBST(bst));
        System.out.println("P3 LCA(2, 7):    " + lowestCommonAncestor(bst, left, right.right).val);
        System.out.println("P4 Codec Round:  " + levelOrder(deserialize(serialize(bst))));
        System.out.println("P5 Max Path Sum: " + maxPathSum(bst));
    }
}
