package Graph_P1_NumberOfIslands;

/**
 * LeetCode 200: Number of Islands
 *
 * Given an m x n 2D binary grid representing a map of '1's (land) and '0's (water),
 * return the number of islands.
 *
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N) worst-case recursion/queue space
 */
public class Graph_P1_NumberOfIslands {

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        return numIslandsDFS(grid);
    }

    public int numIslandsDFS(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    dfs(grid, r, c);
                }
            }
        }
        return islands;
    }

    private void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') {
            return;
        }
        grid[r][c] = '0';
        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);
    }
}
