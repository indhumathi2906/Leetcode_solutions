package Tree_P4_SerializeDeserializeBinaryTree;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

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
        StringBuilder sb = new StringBuilder();
        buildPreorder(root, sb);
        return sb.toString();
    }

    private void buildPreorder(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append(NULL_MARKER).append(DELIMITER);
            return;
        }
        sb.append(node.val).append(DELIMITER);
        buildPreorder(node.left, sb);
        buildPreorder(node.right, sb);
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty() || data.equals(NULL_MARKER)) {
            return null;
        }
        return deserializeDFS(data);
    }

    public TreeNode deserializeDFS(String data) {
        Queue<String> tokens = new LinkedList<>(Arrays.asList(data.split(DELIMITER)));
        return parsePreorder(tokens);
    }

    private TreeNode parsePreorder(Queue<String> tokens) {
        String token = tokens.poll();
        if (token == null || token.equals(NULL_MARKER)) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(token));
        node.left = parsePreorder(tokens);
        node.right = parsePreorder(tokens);
        return node;
    }
}
