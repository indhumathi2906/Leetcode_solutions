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

    // Approach 1: Preorder with explicit '#' sentinels uniquely determines the binary tree structure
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

    // Approach 2: Level-order BFS pairs every popped parent with the next two tokens (left, right)
    public String serializeBFS(TreeNode root) {
        if (root == null) return NULL_MARKER;
        StringBuilder sb = new StringBuilder();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode curr = queue.poll();
            if (curr == null) {
                sb.append(NULL_MARKER).append(DELIMITER);
            } else {
                sb.append(curr.val).append(DELIMITER);
                queue.offer(curr.left);
                queue.offer(curr.right);
            }
        }
        return sb.toString();
    }

    public TreeNode deserializeBFS(String data) {
        if (data == null || data.isEmpty() || data.equals(NULL_MARKER)) return null;
        String[] tokens = data.split(DELIMITER);
        if (tokens[0].equals(NULL_MARKER)) return null;

        TreeNode root = new TreeNode(Integer.parseInt(tokens[0]));
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int idx = 1;

        while (!queue.isEmpty() && idx < tokens.length) {
            TreeNode parent = queue.poll();
            if (!tokens[idx].equals(NULL_MARKER)) {
                parent.left = new TreeNode(Integer.parseInt(tokens[idx]));
                queue.offer(parent.left);
            }
            idx++;
            if (idx < tokens.length && !tokens[idx].equals(NULL_MARKER)) {
                parent.right = new TreeNode(Integer.parseInt(tokens[idx]));
                queue.offer(parent.right);
            }
            idx++;
        }
        return root;
    }

    public boolean areIdentical(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null || a.val != b.val) return false;
        return areIdentical(a.left, b.left) && areIdentical(a.right, b.right);
    }

    public static void main(String[] args) {
        Tree_P4_SerializeDeserializeBinaryTree codec = new Tree_P4_SerializeDeserializeBinaryTree();
        TreeNode root = new TreeNode(1,
                new TreeNode(2),
                new TreeNode(3, new TreeNode(4), new TreeNode(5)));

        String dfsEncoded = codec.serializeDFS(root);
        String bfsEncoded = codec.serializeBFS(root);
        System.out.println("Test 1 DFS Encoded:         " + dfsEncoded);
        System.out.println("Test 1 DFS Roundtrip Match: " + codec.areIdentical(root, codec.deserializeDFS(dfsEncoded)));
        System.out.println("Test 2 BFS Roundtrip Match: " + codec.areIdentical(root, codec.deserializeBFS(bfsEncoded)));
        System.out.println("Test 3 Empty Tree:          " + codec.deserialize(codec.serialize(null)));
    }
}
