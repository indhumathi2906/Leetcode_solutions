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
        return 0;
    }
}
