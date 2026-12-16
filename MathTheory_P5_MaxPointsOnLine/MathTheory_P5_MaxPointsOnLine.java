package MathTheory_P5_MaxPointsOnLine;

import java.util.*;

/**
 * LeetCode 149: Max Points on a Line
 * Given an array of 2D integer points, return the maximum number of points
 * that lie on the exact same straight line.
 */
public class MathTheory_P5_MaxPointsOnLine {

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    public int maxPoints(int[][] points) {
        if (points == null) return 0;
        if (points.length <= 2) return points.length;
        return 2;
    }
}
