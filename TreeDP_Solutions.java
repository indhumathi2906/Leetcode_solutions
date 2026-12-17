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

    // 4. LC 543: Diameter of Binary Tree
    public static int diameterOfBinaryTree(TreeNode root) {
        int[] best = {0};
        heightDfs(root, best);
        return best[0];
    }

    private static int heightDfs(TreeNode node, int[] best) {
        if (node == null) return 0;
        int lh = heightDfs(node.left, best), rh = heightDfs(node.right, best);
        best[0] = Math.max(best[0], lh + rh);
        return 1 + Math.max(lh, rh);
    }

    // 5. LC 329: Longest Increasing Path in a Matrix
    public static int longestIncreasingPath(int[][] matrix) {
        int rows = matrix.length, cols = matrix[0].length, best = 0;
        int[][] memo = new int[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, lipDfs(matrix, r, c, memo));
            }
        }
        return best;
    }

    private static int lipDfs(int[][] g, int r, int c, int[][] memo) {
        if (memo[r][c] != 0) return memo[r][c];
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int bestChild = 0;
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < g.length && nc >= 0 && nc < g[0].length && g[nr][nc] > g[r][c]) {
                bestChild = Math.max(bestChild, lipDfs(g, nr, nc, memo));
            }
        }
        return memo[r][c] = 1 + bestChild;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.right = new TreeNode(3);
        root.right.right = new TreeNode(1);
        System.out.println("House Robber III: " + rob(root));
        System.out.println("Cameras: " + minCameraCover(root));
        System.out.println("Diameter: " + diameterOfBinaryTree(root));
        System.out.println("Tree Distances: "
                + Arrays.toString(sumOfDistancesInTree(4, new int[][]{{0, 1}, {0, 2}, {1, 3}})));
        System.out.println("Matrix LIP: "
                + longestIncreasingPath(new int[][]{{9, 9, 4}, {6, 6, 8}, {2, 1, 1}}));
    }
}
