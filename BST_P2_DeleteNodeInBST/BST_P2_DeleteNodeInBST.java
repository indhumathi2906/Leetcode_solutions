package BST_P2_DeleteNodeInBST;

import java.util.*;

/**
 * LeetCode 450: Delete Node in a BST
 * Delete a node with the given key from a BST in O(H) time while preserving BST validity.
 */
public class BST_P2_DeleteNodeInBST {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private TreeNode findMinNode(TreeNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    /**
     * Approach 1: Recursive Deletion Using Inorder Successor Replacement.
     * Time Complexity: O(H), Space Complexity: O(H).
     */
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            TreeNode successor = findMinNode(root.right);
            // Replace deleted value with smallest node in right subtree, then remove that leaf/single-child duplicate
            root.val = successor.val;
            root.right = deleteNode(root.right, successor.val);
        }
        return root;
    }

    /**
     * Approach 2: True O(1)-Space Iterative Deletion Rewiring Tree Pointers Directly.
     * Never copies payload values (useful when nodes carry immutable IDs or heavy data).
     * Time Complexity: O(H), Space Complexity: O(1).
     */
    public TreeNode deleteNodeIterative(TreeNode root, int key) {
        TreeNode parent = null;
        TreeNode curr = root;

        while (curr != null && curr.val != key) {
            parent = curr;
            curr = (key < curr.val) ? curr.left : curr.right;
        }
        if (curr == null) return root;

        TreeNode replacement = rebuildSubtreeWithoutRoot(curr);
        if (parent == null) return replacement;
        if (parent.left == curr) parent.left = replacement;
        else parent.right = replacement;
        return root;
    }

    private TreeNode rebuildSubtreeWithoutRoot(TreeNode target) {
        if (target.left == null) return target.right;
        if (target.right == null) return target.left;

        TreeNode successorParent = target;
        TreeNode successor = target.right;
        while (successor.left != null) {
            successorParent = successor;
            successor = successor.left;
        }
        // Promote successor node cleanly while preserving any right subtree attached to successor
        if (successorParent != target) {
            successorParent.left = successor.right;
            successor.right = target.right;
        }
        successor.left = target.left;
        return successor;
    }

    /**
     * Approach 3: Symmetric Inorder Predecessor Deletion Variant (Max of Left Subtree).
     */
    public TreeNode deleteNodeWithPredecessor(TreeNode root, int key) {
        if (root == null) return null;
        if (key < root.val) {
            root.left = deleteNodeWithPredecessor(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNodeWithPredecessor(root.right, key);
        } else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            TreeNode pred = root.left;
            while (pred.right != null) pred = pred.right;
            root.val = pred.val;
            root.left = deleteNodeWithPredecessor(root.left, pred.val);
        }
        return root;
    }

    /**
     * Helper: Insert a key into a BST recursively (useful for building test trees).
     */
    public TreeNode insert(TreeNode root, int val) {
        if (root == null) return new TreeNode(val);
        if (val < root.val) root.left = insert(root.left, val);
        else if (val > root.val) root.right = insert(root.right, val);
        return root;
    }

    /**
     * Helper: Return sorted inorder values to confirm valid BST structure after deletion.
     */
    public List<Integer> inorder(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        inorderDfs(root, list);
        return list;
    }

    private void inorderDfs(TreeNode n, List<Integer> out) {
        if (n == null) return;
        inorderDfs(n.left, out);
        out.add(n.val);
        inorderDfs(n.right, out);
    }

    private TreeNode buildSample() {
        TreeNode r = null;
        for (int v : new int[]{5, 3, 6, 2, 4, 7}) r = insert(r, v);
        return r;
    }

    public static void main(String[] args) {
        BST_P2_DeleteNodeInBST solver = new BST_P2_DeleteNodeInBST();
        TreeNode a = solver.deleteNode(solver.buildSample(), 3);
        TreeNode b = solver.deleteNodeIterative(solver.buildSample(), 5);
        TreeNode c = solver.deleteNodeWithPredecessor(solver.buildSample(), 3);
        System.out.println("Recursive Delete(3): " + solver.inorder(a));
        System.out.println("Iterative Delete Root(5): " + solver.inorder(b));
        System.out.println("Predecessor Delete(3): " + solver.inorder(c));
    }
}
