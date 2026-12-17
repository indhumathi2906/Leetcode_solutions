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

    /**
     * Approach 2: Exact 3-State Dynamic Programming Tuple.
     * state[0]: strict subtree covered, camera placed AT node.
     * state[1]: strict subtree covered, NO camera at node (monitored by child).
     * state[2]: children covered, node itself left unmonitored for parent to cover.
     */
    public int minCameraCoverDP(TreeNode root) {
        int[] dp = solveDP(root);
        return Math.min(dp[0], dp[1]);
    }

    private int[] solveDP(TreeNode node) {
        if (node == null) {
            return new int[]{Integer.MAX_VALUE / 4, 0, 0};
        }
        int[] l = solveDP(node.left);
        int[] r = solveDP(node.right);

        int lMin12 = Math.min(l[0], l[1]);
        int rMin12 = Math.min(r[0], r[1]);

        int placeHere = 1 + Math.min(l[2], lMin12) + Math.min(r[2], rMin12);
        int coveredByChild = Math.min(l[0] + rMin12, r[0] + lMin12);
        int uncoveredWaitParent = l[1] + r[1];
        return new int[]{placeHere, coveredByChild, uncoveredWaitParent};
    }
}
