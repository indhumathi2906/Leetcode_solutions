package Graph_P1_NumberOfIslands;

import java.util.LinkedList;
import java.util.Queue;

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

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        return numIslandsDFS(grid);
    }

    // Approach 1: DFS flood fill marks visited land cells as '0' in-place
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
        for (int[] dir : DIRECTIONS) {
            dfs(grid, r + dir[0], c + dir[1]);
        }
    }

    // Approach 2: Iterative BFS avoids deep recursion stacks on large grids
    public int numIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        int islands = 0;
        Queue<int[]> queue = new LinkedList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    // Mark visited upon enqueueing to prevent duplicate queue insertions
                    grid[r][c] = '0';
                    queue.offer(new int[]{r, c});

                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        for (int[] dir : DIRECTIONS) {
                            int nr = cell[0] + dir[0];
                            int nc = cell[1] + dir[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return islands;
    }

    // Approach 3: Union-Find preserves original grid while merging adjacent land components
    public int numIslandsUnionFind(char[][] grid) {
        if (grid == null || grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        UnionFind uf = new UnionFind(grid);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    int id = r * cols + c;
                    if (r + 1 < rows && grid[r + 1][c] == '1') uf.union(id, (r + 1) * cols + c);
                    if (c + 1 < cols && grid[r][c + 1] == '1') uf.union(id, r * cols + (c + 1));
                }
            }
        }
        return uf.getCount();
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;
        private int count;

        UnionFind(char[][] grid) {
            int rows = grid.length;
            int cols = grid[0].length;
            parent = new int[rows * cols];
            rank = new int[rows * cols];
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] == '1') {
                        int id = r * cols + c;
                        parent[id] = id;
                        count++;
                    }
                }
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int x, int y) {
            int rx = find(x);
            int ry = find(y);
            if (rx != ry) {
                if (rank[rx] > rank[ry]) parent[ry] = rx;
                else if (rank[rx] < rank[ry]) parent[rx] = ry;
                else {
                    parent[ry] = rx;
                    rank[rx]++;
                }
                count--;
            }
        }

        int getCount() {
            return count;
        }
    }

    private static char[][] copyGrid(char[][] grid) {
        char[][] copy = new char[grid.length][];
        for (int i = 0; i < grid.length; i++) {
            copy[i] = grid[i].clone();
        }
        return copy;
    }

    public static void main(String[] args) {
        Graph_P1_NumberOfIslands solver = new Graph_P1_NumberOfIslands();
        char[][] grid1 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        char[][] grid2 = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };
        System.out.println("Test 1 DFS: " + solver.numIslandsDFS(copyGrid(grid1)));
        System.out.println("Test 1 BFS: " + solver.numIslandsBFS(copyGrid(grid1)));
        System.out.println("Test 1 UF:  " + solver.numIslandsUnionFind(copyGrid(grid1)));
        System.out.println("Test 2 DFS: " + solver.numIslandsDFS(copyGrid(grid2)));
    }
}
