package ParamBS_P4_MagneticForceTwoBalls;

import java.util.*;

/**
 * LeetCode 1552: Magnetic Force Between Two Balls (Aggressive Cows Pattern)
 * Place m balls into sorted basket positions so the minimum distance between any two balls
 * is as large as possible.
 */
public class ParamBS_P4_MagneticForceTwoBalls {

    private boolean canPlace(int[] pos, int m, int minForce) {
        int placed = 1;
        int lastPos = pos[0];
        for (int i = 1; i < pos.length; i++) {
            if (pos[i] - lastPos >= minForce) {
                placed++;
                lastPos = pos[i];
                if (placed == m) return true;
            }
        }
        return false;
    }

    /**
     * Approach 1: Upper-Bound Parametric Binary Search on Minimum Distance.
     * Upper bound is (maxPos - minPos) / (m - 1) by pigeonhole principle.
     * Time Complexity: O(N log N + N log(Span/(m-1))), Space Complexity: O(1) extra.
     */
    public int maxDistance(int[] position, int m) {
        if (position == null || position.length < m || m < 2) return 0;
        int[] sorted = position.clone();
        Arrays.sort(sorted);

        int lo = 1;
        // By pigeonhole principle, m balls across [min, max] cannot exceed span/(m-1) spacing
        int hi = (sorted[sorted.length - 1] - sorted[0]) / (m - 1);
        int best = 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (canPlace(sorted, m, mid)) {
                best = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return best;
    }

    /**
     * Approach 2: Binary-Jump Placement Checker (O(M log N) Feasibility Check).
     * Faster than O(N) linear scan when N >> M.
     */
    public int maxDistanceJumpCheck(int[] position, int m) {
        int[] sorted = position.clone();
        Arrays.sort(sorted);

        int lo = 1;
        int hi = (sorted[sorted.length - 1] - sorted[0]) / (m - 1);
        while (lo < hi) {
            // Bias midpoint upward (+1) in maximize-feasible binary search to avoid infinite loop
            int mid = lo + (hi - lo + 1) / 2;
            if (canPlaceWithBinaryJump(sorted, m, mid)) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return lo;
    }

    private boolean canPlaceWithBinaryJump(int[] pos, int m, int dist) {
        int idx = 0;
        for (int ball = 1; ball < m; ball++) {
            int needed = pos[idx] + dist;
            int lo = idx + 1, hi = pos.length;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (pos[mid] < needed) lo = mid + 1;
                else hi = mid;
            }
            if (lo >= pos.length) return false;
            idx = lo;
        }
        return true;
    }

    /**
     * Approach 3: Reconstruct the Chosen Basket Coordinates Achieving Optimal Force.
     */
    public int[] selectOptimalBaskets(int[] position, int m) {
        int[] sorted = position.clone();
        Arrays.sort(sorted);
        int optForce = maxDistance(sorted, m);

        int[] chosen = new int[m];
        chosen[0] = sorted[0];
        int count = 1;
        for (int i = 1; i < sorted.length && count < m; i++) {
            if (sorted[i] - chosen[count - 1] >= optForce) {
                chosen[count++] = sorted[i];
            }
        }
        return chosen;
    }

    /**
     * Helper: Compute exact minimum gap across any sorted array of chosen positions.
     */
    public int actualMinimumGap(int[] chosenSorted) {
        int minGap = Integer.MAX_VALUE;
        for (int i = 1; i < chosenSorted.length; i++) {
            minGap = Math.min(minGap, chosenSorted[i] - chosenSorted[i - 1]);
        }
        return minGap == Integer.MAX_VALUE ? 0 : minGap;
    }

    public static void main(String[] args) {
        ParamBS_P4_MagneticForceTwoBalls solver = new ParamBS_P4_MagneticForceTwoBalls();
        int[] pos1 = {1, 2, 3, 4, 7};
        int[] pos2 = {5, 4, 3, 2, 1, 1000000000};
        int[] chosen = solver.selectOptimalBaskets(pos1, 3);
        System.out.println("Max Min Force (pos1, m=3): " + solver.maxDistance(pos1, 3));
        System.out.println("Jump Check Force (pos2, m=2): "
                + solver.maxDistanceJumpCheck(pos2, 2));
        System.out.println("Chosen Baskets: " + Arrays.toString(chosen)
                + ", Verified Gap: " + solver.actualMinimumGap(chosen));
    }
}
