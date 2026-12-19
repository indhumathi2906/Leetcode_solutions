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
}
