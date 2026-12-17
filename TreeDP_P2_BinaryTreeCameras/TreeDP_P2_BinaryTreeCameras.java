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

        // Any uncovered child obligates placing a camera on the current parent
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

        // Placing a camera at `node` covers both children, so they may be in state 0, 1, or 2
        int placeHere = 1 + Math.min(l[2], lMin12) + Math.min(r[2], rMin12);
        int coveredByChild = Math.min(l[0] + rMin12, r[0] + lMin12);
        int uncoveredWaitParent = l[1] + r[1];
        return new int[]{placeHere, coveredByChild, uncoveredWaitParent};
    }

    /**
     * Approach 3: Level-Safe Iterative Post-Order 3-State Greedy.
     */
    public int minCameraCoverIterative(TreeNode root) {
        if (root == null) return 0;
        java.util.Map<TreeNode, Integer> state = new java.util.HashMap<>();
        java.util.Deque<TreeNode> stack = new java.util.ArrayDeque<>();
        TreeNode cur = root;
        TreeNode last = null;
        int cams = 0;

        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.push(cur);
                cur = cur.left;
            }
            TreeNode peek = stack.peek();
            if (peek.right != null && last != peek.right) {
                cur = peek.right;
            } else {
                stack.pop();
                int l = state.getOrDefault(peek.left, COVERED);
                int r = state.getOrDefault(peek.right, COVERED);
                if (l == UNCOVERED || r == UNCOVERED) {
                    cams++;
                    state.put(peek, HAS_CAMERA);
                } else if (l == HAS_CAMERA || r == HAS_CAMERA) {
                    state.put(peek, COVERED);
                } else {
                    state.put(peek, UNCOVERED);
                }
                last = peek;
            }
        }
        if (state.get(root) == UNCOVERED) cams++;
        return cams;
    }

    /**
     * Helper: Collect node values where greedy post-order places cameras.
     */
    public java.util.List<Integer> cameraNodeValues(TreeNode root) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        collectCameras(root, list);
        return list;
    }

    private int collectCameras(TreeNode node, java.util.List<Integer> list) {
        if (node == null) return COVERED;
        int l = collectCameras(node.left, list);
        int r = collectCameras(node.right, list);
        if (l == UNCOVERED || r == UNCOVERED) {
            list.add(node.val);
            return HAS_CAMERA;
        }
        if (l == HAS_CAMERA || r == HAS_CAMERA) {
            return COVERED;
        }
        return UNCOVERED;
    }

    public static void main(String[] args) {
        TreeDP_P2_BinaryTreeCameras solver = new TreeDP_P2_BinaryTreeCameras();
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(3);
        root.left.left.left = new TreeNode(4);
        root.left.left.left.right = new TreeNode(5);
        System.out.println("Greedy Cameras: " + solver.minCameraCover(root));
        System.out.println("Exact DP Cameras: " + solver.minCameraCoverDP(root));
        System.out.println("Iterative Cameras: " + solver.minCameraCoverIterative(root));
        System.out.println("Camera node values: " + solver.cameraNodeValues(root));
    }
}
