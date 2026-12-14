package RangeQuery_P5_FallingSquares;

import java.util.*;

/**
 * LeetCode 699: Falling Squares
 * Drop axis-aligned squares [left, sideLength] and return the running maximum height
 * of the skyline after each drop.
 */
public class RangeQuery_P5_FallingSquares {

    private int[] compressCoordinates(int[][] positions) {
        int n = positions.length;
        int[] raw = new int[2 * n];
        for (int i = 0; i < n; i++) {
            raw[2 * i] = positions[i][0];
            raw[2 * i + 1] = positions[i][0] + positions[i][1] - 1;
        }
        Arrays.sort(raw);
        int uniq = 0;
        for (int x : raw) {
            if (uniq == 0 || raw[uniq - 1] != x) raw[uniq++] = x;
        }
        return Arrays.copyOf(raw, uniq);
    }

    public List<Integer> fallingSquares(int[][] positions) {
        if (positions == null || positions.length == 0) return new ArrayList<>();
        return new ArrayList<>();
    }
}
