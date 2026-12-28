package GridDP_P4_CherryPickup;

import java.util.*;

/**
 * LeetCode 741: Cherry Pickup
 * Collect the maximum cherries walking (0,0)->(n-1,n-1) down/right then back (n-1,n-1)->(0,0) up/left,
 * where thorns (-1) block movement and each cherry cell is picked at most once.
 */
public class GridDP_P4_CherryPickup {

    public int cherryPickup(int[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int n = grid.length;
        if (grid[0][0] == -1 || grid[n - 1][n - 1] == -1) return 0;
        return 0;
    }
}
