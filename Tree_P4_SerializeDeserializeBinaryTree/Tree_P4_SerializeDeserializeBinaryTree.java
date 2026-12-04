package Tree_P4_SerializeDeserializeBinaryTree;

/**
 * LeetCode 297: Serialize and Deserialize Binary Tree
 *
 * Design an algorithm to serialize and deserialize a binary tree into a compact string
 * representation and reconstruct the exact tree structure.
 *
 * Time Complexity: O(N) for both serialize and deserialize
 * Space Complexity: O(N)
 */
public class Tree_P4_SerializeDeserializeBinaryTree {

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

    private static final String NULL_MARKER = "#";
    private static final String DELIMITER = ",";

    public String serialize(TreeNode root) {
        if (root == null) return NULL_MARKER;
        return serializeDFS(root);
    }

    public String serializeDFS(TreeNode root) {
        return NULL_MARKER;
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty() || data.equals(NULL_MARKER)) {
            return null;
        }
        return null;
    }
}
