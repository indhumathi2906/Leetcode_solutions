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

    /**
     * Approach 1: Normalized Integer Slope HashMap per Anchor Point.
     * Avoids floating-point precision drift using reduced (dy / g, dx / g) packed as 64-bit key.
     * Time Complexity: O(N^2), Space Complexity: O(N).
     */
    public int maxPoints(int[][] points) {
        if (points == null) return 0;
        int n = points.length;
        if (n <= 2) return n;

        int maxLine = 2;
        for (int i = 0; i < n; i++) {
            Map<Long, Integer> slopeCounts = new HashMap<>();
            int duplicates = 0;
            int localMax = 0;

            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                if (dx == 0 && dy == 0) {
                    duplicates++;
                    continue;
                }
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                // Canonicalize vector sign so (-dx, -dy) and (dx, dy) share one key
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                long key = (((long) dy) << 32) ^ (dx & 0xffffffffL);
                int cnt = slopeCounts.getOrDefault(key, 0) + 1;
                slopeCounts.put(key, cnt);
                localMax = Math.max(localMax, cnt);
            }
            maxLine = Math.max(maxLine, localMax + duplicates + 1);
            // Remaining points cannot exceed maxLine once n - i <= maxLine
            if (maxLine >= n - i) break;
        }
        return maxLine;
    }

    /**
     * Approach 2: Cross-Product Collinearity Check (Zero Division/Hash Allocation).
     * Three points (i, j, k) are collinear iff (xj - xi)*(yk - yi) == (yj - yi)*(xk - xi).
     */
    public int maxPointsCrossProduct(int[][] points) {
        if (points == null) return 0;
        int n = points.length;
        if (n <= 2) return n;

        int best = 2;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long dx1 = points[j][0] - points[i][0];
                long dy1 = points[j][1] - points[i][1];
                if (dx1 == 0 && dy1 == 0) continue;

                int count = 2;
                for (int k = j + 1; k < n; k++) {
                    long dx2 = points[k][0] - points[i][0];
                    long dy2 = points[k][1] - points[i][1];
                    if (dx1 * dy2 == dy1 * dx2) {
                        count++;
                    }
                }
                best = Math.max(best, count);
            }
        }
        return best;
    }

    /**
     * Approach 3: Canonical String Key Slope Map (Readable Debug Variant).
     */
    public int maxPointsStringSlope(int[][] points) {
        if (points == null) return 0;
        int n = points.length;
        if (n <= 2) return n;
        int best = 1;

        for (int i = 0; i < n; i++) {
            Map<String, Integer> map = new HashMap<>();
            int same = 0;
            int local = 0;
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                if (dx == 0 && dy == 0) {
                    same++;
                    continue;
                }
                int g = gcd(Math.abs(dx), Math.abs(dy));
                dx /= g;
                dy /= g;
                if (dx < 0 || (dx == 0 && dy < 0)) {
                    dx = -dx;
                    dy = -dy;
                }
                String key = dy + "/" + dx;
                int c = map.merge(key, 1, Integer::sum);
                local = Math.max(local, c);
            }
            best = Math.max(best, local + same + 1);
        }
        return best;
    }

    /**
     * Helper: Test whether any 3 distinct points in the set are strictly collinear.
     */
    public boolean hasCollinearTriple(int[][] points) {
        return maxPoints(points) >= 3;
    }

    public static void main(String[] args) {
        MathTheory_P5_MaxPointsOnLine solver = new MathTheory_P5_MaxPointsOnLine();
        int[][] pts = {{1, 1}, {3, 2}, {5, 3}, {4, 1}, {2, 3}, {1, 4}};
        int[][] vertical = {{0, 0}, {0, 1}, {0, -5}, {2, 3}};
        System.out.println("Packed Slope Map: " + solver.maxPoints(pts));
        System.out.println("Cross Product: " + solver.maxPointsCrossProduct(pts));
        System.out.println("Vertical String Slope: " + solver.maxPointsStringSlope(vertical));
        System.out.println("Has collinear triple: " + solver.hasCollinearTriple(pts));
    }
}
