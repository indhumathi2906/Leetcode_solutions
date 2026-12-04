package Tree_P3_LowestCommonAncestor;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode 236: Lowest Common Ancestor of a Binary Tree
 *
 * Given a binary tree and two nodes p and q, find the lowest common ancestor (LCA)
 * of the two given nodes in the tree.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(H) recursive / O(N) iterative parent map
 */
public class Tree_P3_LowestCommonAncestor {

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

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        return lowestCommonAncestorRecursive(root, p, q);
    }

    // Approach 1: Post-order DFS bubbles up the first split node where both sides find a target
    public TreeNode lowestCommonAncestorRecursive(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root;
        }
        TreeNode left = lowestCommonAncestorRecursive(root.left, p, q);
        TreeNode right = lowestCommonAncestorRecursive(root.right, p, q);

        // If p and q lie in opposite subtrees, current node is their LCA
        if (left != null && right != null) {
            return root;
        }
        return left != null ? left : right;
    }

    // Approach 2: Record parent pointers until both targets are seen, then walk up to first intersection
    public TreeNode lowestCommonAncestorIterative(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null) return null;
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        parent.put(root, null);
        stack.push(root);

        while (!parent.containsKey(p) || !parent.containsKey(q)) {
            if (stack.isEmpty()) return null;
            TreeNode node = stack.pop();
            if (node.left != null) {
                parent.put(node.left, node);
                stack.push(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                stack.push(node.right);
            }
        }

        Set<TreeNode> ancestors = new HashSet<>();
        while (p != null) {
            ancestors.add(p);
            p = parent.get(p);
        }
        while (!ancestors.contains(q)) {
            q = parent.get(q);
        }
        return q;
    }

    // Approach 3: O(1) space split-point walk when the tree satisfies BST ordering
    public TreeNode lowestCommonAncestorBST(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) {
                curr = curr.left;
            } else if (p.val > curr.val && q.val > curr.val) {
                curr = curr.right;
            } else {
                return curr;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        Tree_P3_LowestCommonAncestor solver = new Tree_P3_LowestCommonAncestor();
        TreeNode n4 = new TreeNode(4);
        TreeNode n5 = new TreeNode(5, new TreeNode(6), new TreeNode(2, new TreeNode(7), n4));
        TreeNode n1 = new TreeNode(1, new TreeNode(0), new TreeNode(8));
        TreeNode root = new TreeNode(3, n5, n1);

        TreeNode bstLeft = new TreeNode(2);
        TreeNode bstRight = new TreeNode(8);
        TreeNode bstRoot = new TreeNode(6, bstLeft, bstRight);

        System.out.println("Test 1 Recursive LCA(5,1): " + solver.lowestCommonAncestorRecursive(root, n5, n1).val);
        System.out.println("Test 2 Iterative LCA(5,4): " + solver.lowestCommonAncestorIterative(root, n5, n4).val);
        System.out.println("Test 3 BST LCA(2,8):       " + solver.lowestCommonAncestorBST(bstRoot, bstLeft, bstRight).val);
    }
}
