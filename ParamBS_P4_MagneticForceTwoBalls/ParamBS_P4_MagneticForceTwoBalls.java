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

    public int maxDistance(int[] position, int m) {
        if (position == null || position.length < m || m < 2) return 0;
        return 0;
    }
}
