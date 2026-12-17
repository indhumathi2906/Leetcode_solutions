package TreeDP_P2_BinaryTreeCameras;

/**
 * LeetCode 968: Binary Tree Cameras
 * Place the minimum number of cameras on tree nodes such that every node
 * is monitored by itself, its parent, or an immediate child.
 */
public class TreeDP_P2_BinaryTreeCameras {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    private static final int UNCOVERED = 0;
    private static final int HAS_CAMERA = 1;
    private static final int COVERED = 2;

    public int minCameraCover(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        return 0;
    }
}
