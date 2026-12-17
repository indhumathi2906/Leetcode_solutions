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

    /**
     * Approach 1: Greedy Bottom-Up 3-State Post-Order Traversal.
     * Places cameras on parents of leaves rather than leaves themselves.
     * Time Complexity: O(N), Space Complexity: O(H).
     */
    public int minCameraCover(TreeNode root) {
        if (root == null) return 0;
        int[] cameras = {0};
        if (dfsState(root, cameras) == UNCOVERED) {
            cameras[0]++;
        }
        return cameras[0];
    }

    private int dfsState(TreeNode node, int[] cameras) {
        if (node == null) return COVERED;
        int left = dfsState(node.left, cameras);
        int right = dfsState(node.right, cameras);

        if (left == UNCOVERED || right == UNCOVERED) {
            cameras[0]++;
            return HAS_CAMERA;
        }
        if (left == HAS_CAMERA || right == HAS_CAMERA) {
            return COVERED;
        }
        return UNCOVERED;
    }
}
