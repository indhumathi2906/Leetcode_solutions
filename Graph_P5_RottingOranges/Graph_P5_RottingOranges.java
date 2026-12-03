package Graph_P5_RottingOranges;

import java.util.LinkedList;
import java.util.Queue;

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

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int orangesRotting(int[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        return orangesRottingMultiSourceBFS(copyGrid(grid));
    }

    // Approach 1: Multi-source BFS starts from all initially rotten oranges simultaneously
    public int orangesRottingMultiSourceBFS(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        Queue<int[]> queue = new LinkedList<>();
        int freshCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    queue.offer(new int[]{r, c});
                } else if (grid[r][c] == 1) {
                    freshCount++;
                }
            }
        }

        if (freshCount == 0) return 0;

        int minutes = 0;
        // Stop early once all fresh oranges have rotted to avoid counting an extra empty wave
        while (!queue.isEmpty() && freshCount > 0) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                int[] cell = queue.poll();
                for (int[] dir : DIRECTIONS) {
                    int nr = cell[0] + dir[0];
                    int nc = cell[1] + dir[1];
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        freshCount--;
                        queue.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;
        }
        return freshCount == 0 ? minutes : -1;
    }

    // Approach 2: O(1) extra space wave propagation encodes minute offset into cell values (>= 2)
    public int orangesRottingInPlaceWave(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int timestamp = 2;

        while (propagateWave(grid, rows, cols, timestamp)) {
            timestamp++;
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) return -1;
            }
        }
        return timestamp - 2;
    }

    private boolean propagateWave(int[][] grid, int rows, int cols, int timestamp) {
        boolean changed = false;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == timestamp) {
                    for (int[] dir : DIRECTIONS) {
                        int nr = r + dir[0];
                        int nc = c + dir[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == 1) {
                            grid[nr][nc] = timestamp + 1;
                            changed = true;
                        }
                    }
                }
            }
        }
        return changed;
    }

    private static int[][] copyGrid(int[][] grid) {
        int[][] copy = new int[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    public static void main(String[] args) {
        Graph_P5_RottingOranges solver = new Graph_P5_RottingOranges();
        int[][] grid1 = {{2, 1, 1}, {1, 1, 0}, {0, 1, 1}};
        int[][] grid2 = {{2, 1, 1}, {0, 1, 1}, {1, 0, 1}};
        int[][] grid3 = {{0, 2}};
        System.out.println("Test 1 BFS:  " + solver.orangesRotting(grid1));
        System.out.println("Test 1 Wave: " + solver.orangesRottingInPlaceWave(copyGrid(grid1)));
        System.out.println("Test 2 BFS:  " + solver.orangesRotting(grid2));
        System.out.println("Test 3 BFS:  " + solver.orangesRotting(grid3));
    }
}
