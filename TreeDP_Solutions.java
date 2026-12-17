import java.util.*;

/**
 * Combined Master Java File: Tree DP, Re-rooting & DAG DP Series
 * Covers LC 337 (House Robber III), LC 968 (Binary Tree Cameras),
 * LC 834 (Sum of Distances in Tree), LC 543 (Diameter of Binary Tree),
 * and LC 329 (Longest Increasing Path in a Matrix).
 */
public class TreeDP_Solutions {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // 1. LC 337: House Robber III
    public static int rob(TreeNode root) {
        int[] res = robDfs(root);
        return Math.max(res[0], res[1]);
    }

    private static int[] robDfs(TreeNode node) {
        if (node == null) return new int[]{0, 0};
        int[] l = robDfs(node.left), r = robDfs(node.right);
        return new int[]{
            Math.max(l[0], l[1]) + Math.max(r[0], r[1]),
            node.val + l[0] + r[0]
        };
    }

    // 2. LC 968: Binary Tree Cameras
    public static int minCameraCover(TreeNode root) {
        int[] cams = {0};
        if (cameraDfs(root, cams) == 0) cams[0]++;
        return cams[0];
    }

    private static int cameraDfs(TreeNode node, int[] cams) {
        if (node == null) return 2;
        int l = cameraDfs(node.left, cams), r = cameraDfs(node.right, cams);
        if (l == 0 || r == 0) {
            cams[0]++;
            return 1;
        }
        return (l == 1 || r == 1) ? 2 : 0;
    }

    // 3. LC 834: Sum of Distances in Tree (Re-rooting DP)
    public static int[] sumOfDistancesInTree(int n, int[][] edges) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());
        for (int[] e : edges) {
            adj.get(e[0]).add(e[1]);
            adj.get(e[1]).add(e[0]);
        }
        int[] count = new int[n], ans = new int[n];
        Arrays.fill(count, 1);
        postDist(0, -1, adj, count, ans);
        preDist(0, -1, n, adj, count, ans);
        return ans;
    }

    private static void postDist(int u, int p, List<List<Integer>> adj, int[] count, int[] ans) {
        for (int v : adj.get(u)) {
            if (v != p) {
                postDist(v, u, adj, count, ans);
                count[u] += count[v];
                ans[u] += ans[v] + count[v];
            }
        }
    }

    private static void preDist(int u, int p, int n, List<List<Integer>> adj, int[] count, int[] ans) {
        for (int v : adj.get(u)) {
            if (v != p) {
                ans[v] = ans[u] - count[v] + (n - count[v]);
                preDist(v, u, n, adj, count, ans);
            }
        }
    }
}
