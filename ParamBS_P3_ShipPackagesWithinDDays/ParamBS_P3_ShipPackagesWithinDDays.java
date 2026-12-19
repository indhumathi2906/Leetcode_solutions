package ParamBS_P3_ShipPackagesWithinDDays;

import java.util.*;

/**
 * LeetCode 1011: Capacity To Ship Packages Within D Days
 * Find the least weight capacity of a conveyor-belt ship that ships all ordered packages
 * within `days` days.
 */
public class ParamBS_P3_ShipPackagesWithinDDays {

    private int simulateDays(int[] weights, int capacity) {
        int dayCount = 1;
        int currentLoad = 0;
        for (int w : weights) {
            if (currentLoad + w > capacity) {
                dayCount++;
                currentLoad = w;
            } else {
                currentLoad += w;
            }
        }
        return dayCount;
    }

    public int shipWithinDays(int[] weights, int days) {
        if (weights == null || weights.length == 0) return 0;
        return 0;
    }
}
