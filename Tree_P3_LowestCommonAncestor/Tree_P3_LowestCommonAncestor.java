package Tree_P3_LowestCommonAncestor;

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
}
