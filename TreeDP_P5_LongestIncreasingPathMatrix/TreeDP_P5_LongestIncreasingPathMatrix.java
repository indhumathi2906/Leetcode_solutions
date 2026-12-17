package TreeDP_P5_LongestIncreasingPathMatrix;

import java.util.*;

/**
 * LeetCode 329: Longest Increasing Path in a Matrix (DAG DP)
 * Find the length of the longest strictly increasing 4-directional path in a matrix.
 */
public class TreeDP_P5_LongestIncreasingPathMatrix {

    private static final int[][] DIRS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    /**
     * Approach 1: Top-Down DAG Memoized DFS.
     * Strict inequality (next > curr) prevents cycles, so memo[r][c] needs no visited flag.
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] memo = new int[rows][cols];
        int best = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                best = Math.max(best, dfs(matrix, r, c, rows, cols, memo));
            }
        }
        return best;
    }

    private int dfs(int[][] grid, int r, int c, int rows, int cols, int[][] memo) {
        // Strictly increasing edge constraints guarantee an acyclic DAG with safe caching
        if (memo[r][c] != 0) return memo[r][c];
        int maxChild = 0;
        for (int[] d : DIRS) {
            int nr = r + d[0], nc = c + d[1];
            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] > grid[r][c]) {
                maxChild = Math.max(maxChild, dfs(grid, nr, nc, rows, cols, memo));
            }
        }
        memo[r][c] = 1 + maxChild;
        return memo[r][c];
    }

    /**
     * Approach 2: Kahn's Out-Degree Topological Onion Peeling BFS.
     * Peels local maxima layer by layer without recursion.
     * Time Complexity: O(R * C), Space Complexity: O(R * C).
     */
    public int longestIncreasingPathTopological(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] outDegree = new int[rows][cols];
        Deque<int[]> q = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                for (int[] d : DIRS) {
                    int nr = r + d[0], nc = c + d[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                            && matrix[nr][nc] > matrix[r][c]) {
                        outDegree[r][c]++;
                    }
                }
                if (outDegree[r][c] == 0) {
                    q.offer(new int[]{r, c});
                }
            }
        }

        int levels = 0;
        while (!q.isEmpty()) {
            levels++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cur = q.poll();
                int r = cur[0], c = cur[1];
                for (int[] d : DIRS) {
                    int pr = r + d[0], pc = c + d[1];
                    if (pr >= 0 && pr < rows && pc >= 0 && pc < cols
                            && matrix[pr][pc] < matrix[r][c]) {
                        if (--outDegree[pr][pc] == 0) {
                            q.offer(new int[]{pr, pc});
                        }
                    }
                }
            }
        }
        return levels;
    }

    /**
     * Approach 3: Value-Sorted Bottom-Up Grid DP (Implicit DAG Order).
     * Processes cells in descending order so larger neighbors already hold final DP values.
     */
    public int longestIncreasingPathSortedDP(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] cells = new int[rows * cols][3];
        int idx = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[idx][0] = matrix[r][c];
                cells[idx][1] = r;
                cells[idx][2] = c;
                idx++;
            }
        }
        // Reverse-sorted values yield a valid topological ordering for the DAG
        Arrays.sort(cells, (a, b) -> Integer.compare(b[0], a[0]));

        int[][] dp = new int[rows][cols];
        int ans = 1;
        for (int[] cell : cells) {
            int r = cell[1], c = cell[2];
            dp[r][c] = 1;
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && matrix[nr][nc] > matrix[r][c]) {
                    dp[r][c] = Math.max(dp[r][c], 1 + dp[nr][nc]);
                }
            }
            ans = Math.max(ans, dp[r][c]);
        }
        return ans;
    }

    /**
     * Helper: Reconstruct an actual longest increasing path sequence of cell values.
     */
    public List<Integer> reconstructIncreasingPath(int[][] matrix) {
        List<Integer> path = new ArrayList<>();
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return path;
        int rows = matrix.length, cols = matrix[0].length;
        int[][] memo = new int[rows][cols];
        int bestR = 0, bestC = 0, bestLen = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                int len = dfs(matrix, r, c, rows, cols, memo);
                if (len > bestLen) {
                    bestLen = len;
                    bestR = r;
                    bestC = c;
                }
            }
        }

        int r = bestR, c = bestC;
        while (true) {
            path.add(matrix[r][c]);
            int nextR = -1, nextC = -1;
            for (int[] d : DIRS) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols
                        && matrix[nr][nc] > matrix[r][c]
                        && memo[nr][nc] == memo[r][c] - 1) {
                    nextR = nr;
                    nextC = nc;
                    break;
                }
            }
            if (nextR == -1) break;
            r = nextR;
            c = nextC;
        }
        return path;
    }

    public static void main(String[] args) {
        TreeDP_P5_LongestIncreasingPathMatrix solver =
                new TreeDP_P5_LongestIncreasingPathMatrix();
        int[][] grid = {
            {9, 9, 4},
            {6, 6, 8},
            {2, 1, 1}
        };
        System.out.println("Memo DFS Path Len: " + solver.longestIncreasingPath(grid));
        System.out.println("Topological Peel Len: "
                + solver.longestIncreasingPathTopological(grid));
        System.out.println("Value-Sorted DP Len: "
                + solver.longestIncreasingPathSortedDP(grid));
        System.out.println("Reconstructed Path: " + solver.reconstructIncreasingPath(grid));
    }
}
