package Graph_P5_RottingOranges;

/**
 * LeetCode 994: Rotting Oranges
 *
 * Every minute, any fresh orange (1) adjacent 4-directionally to a rotten orange (2) becomes rotten.
 * Return the minimum number of minutes until no cell has a fresh orange, or -1 if impossible.
 *
 * Time Complexity: O(M * N)
 * Space Complexity: O(M * N)
 */
public class Graph_P5_RottingOranges {

    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        return orangesRottingMultiSourceBFS(grid);
    }

    public int orangesRottingMultiSourceBFS(int[][] grid) {
        return 0;
    }
}
