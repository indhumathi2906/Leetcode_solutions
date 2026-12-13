package Interval_P3_MinimumArrowsBurstBalloons;

import java.util.*;

/**
 * LeetCode 452: Minimum Number of Arrows to Burst Balloons
 * Each balloon spans [xStart, xEnd]. Find the minimum arrows shot vertically
 * to burst every balloon (overlap at endpoint still counts).
 */
public class Interval_P3_MinimumArrowsBurstBalloons {

    /**
     * Approach 1: Greedy Sort by End Coordinate (Overflow-Safe Comparator).
     * Note: Uses Integer.compare instead of subtraction to avoid 32-bit int overflow.
     * Time Complexity: O(N log N), Space Complexity: O(log N).
     */
    public int findMinArrowShots(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }
        // Integer.compare prevents signed overflow on extreme coordinates
        Arrays.sort(points, (a, b) -> Integer.compare(a[1], b[1]));

        int arrows = 1;
        int arrowX = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] > arrowX) {
                arrows++;
                arrowX = points[i][1];
            }
        }
        return arrows;
    }

    /**
     * Approach 2: Sort by Start Coordinate + Intersection Tightening.
     * Time Complexity: O(N log N), Space Complexity: O(log N).
     */
    public int findMinArrowShotsByStart(int[][] points) {
        if (points == null || points.length == 0) {
            return 0;
        }
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));

        int arrows = 1;
        int activeEnd = points[0][1];
        for (int i = 1; i < points.length; i++) {
            if (points[i][0] <= activeEnd) {
                // Narrow current piercing window to the right endpoint of the intersection
                activeEnd = Math.min(activeEnd, points[i][1]);
            } else {
                arrows++;
                activeEnd = points[i][1];
            }
        }
        return arrows;
    }

    /**
     * Approach 3: Return Exact Optimal X-Coordinates for Each Arrow Shot.
     */
    public List<Integer> getArrowCoordinates(int[][] points) {
        List<Integer> coords = new ArrayList<>();
        if (points == null || points.length == 0) {
            return coords;
        }
        int[][] copy = Arrays.copyOf(points, points.length);
        Arrays.sort(copy, (a, b) -> Integer.compare(a[1], b[1]));

        int currentX = copy[0][1];
        coords.add(currentX);
        for (int i = 1; i < copy.length; i++) {
            if (copy[i][0] > currentX) {
                currentX = copy[i][1];
                coords.add(currentX);
            }
        }
        return coords;
    }

    /**
     * Helper: Verify that every balloon is pierced by at least one arrow coordinate.
     */
    public boolean verifyArrows(int[][] points, List<Integer> arrowXs) {
        for (int[] balloon : points) {
            boolean hit = false;
            for (int x : arrowXs) {
                if (x >= balloon[0] && x <= balloon[1]) {
                    hit = true;
                    break;
                }
            }
            if (!hit) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Interval_P3_MinimumArrowsBurstBalloons solver = new Interval_P3_MinimumArrowsBurstBalloons();
        int[][] balloons = {{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        int[][] overflowTest = {{-2147483646, -2147483645}, {2147483646, 2147483647}};
        List<Integer> shots = solver.getArrowCoordinates(balloons);
        System.out.println("Min Arrows (End Sort): " + solver.findMinArrowShots(balloons));
        System.out.println("Min Arrows (Start Sort): " + solver.findMinArrowShotsByStart(balloons));
        System.out.println("Overflow Edge Case: " + solver.findMinArrowShots(overflowTest));
        System.out.println("Shots: " + shots + ", Valid: " + solver.verifyArrows(balloons, shots));
    }
}
