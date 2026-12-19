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

    /**
     * Approach 1: Binary Search on Ship Capacity [max(maxWeight, ceil(sum/days)), totalWeight].
     * Time Complexity: O(N log(sum)), Space Complexity: O(1).
     */
    public int shipWithinDays(int[] weights, int days) {
        if (weights == null || weights.length == 0) return 0;
        int maxW = 0;
        int totalW = 0;
        for (int w : weights) {
            maxW = Math.max(maxW, w);
            totalW += w;
        }
        if (days == 1) return totalW;

        // Capacity must carry heaviest single item AND average total weight / days
        int lo = Math.max(maxW, (totalW + days - 1) / days);
        int hi = totalW;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (simulateDays(weights, mid) <= days) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * Approach 2: Prefix-Sum Binary Jump Simulator (O(D log N) per Candidate Capacity).
     * Beats linear O(N) simulation when N is large and `days` is very small.
     */
    public int shipWithinDaysPrefixJump(int[] weights, int days) {
        int n = weights.length;
        int[] prefix = new int[n + 1];
        int maxW = 0;
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + weights[i];
            maxW = Math.max(maxW, weights[i]);
        }

        int lo = Math.max(maxW, (prefix[n] + days - 1) / days);
        int hi = prefix[n];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (canShipJumping(prefix, mid, days)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    private boolean canShipJumping(int[] prefix, int capacity, int maxDays) {
        int n = prefix.length - 1;
        int pos = 0;
        int usedDays = 0;
        while (pos < n && usedDays < maxDays) {
            int target = prefix[pos] + capacity;
            int lo = pos + 1, hi = n;
            while (lo < hi) {
                int mid = lo + (hi - lo + 1) / 2;
                // Find furthest prefix position reachable on the current day within `capacity`
                if (prefix[mid] <= target) {
                    lo = mid;
                } else {
                    hi = mid - 1;
                }
            }
            pos = lo;
            usedDays++;
        }
        return pos == n;
    }

    /**
     * Helper: Build daily shipping schedule lists for the computed optimal capacity.
     */
    public List<List<Integer>> buildDailyManifest(int[] weights, int days) {
        int cap = shipWithinDays(weights, days);
        List<List<Integer>> manifest = new ArrayList<>();
        List<Integer> dayLoad = new ArrayList<>();
        int current = 0;
        for (int w : weights) {
            if (current + w > cap) {
                manifest.add(dayLoad);
                dayLoad = new ArrayList<>();
                current = 0;
            }
            dayLoad.add(w);
            current += w;
        }
        if (!dayLoad.isEmpty()) manifest.add(dayLoad);
        return manifest;
    }

    /**
     * Helper: Return peak ship utilization ratio at minimal feasible capacity.
     */
    public double peakLoadUtilization(int[] weights, int days) {
        int cap = shipWithinDays(weights, days);
        if (cap == 0) return 0.0;
        int maxDay = 0, cur = 0;
        for (int w : weights) {
            if (cur + w > cap) {
                maxDay = Math.max(maxDay, cur);
                cur = w;
            } else {
                cur += w;
            }
        }
        maxDay = Math.max(maxDay, cur);
        return (double) maxDay / cap;
    }

    public static void main(String[] args) {
        ParamBS_P3_ShipPackagesWithinDDays solver = new ParamBS_P3_ShipPackagesWithinDDays();
        int[] weights = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Linear Sim Capacity (5 days): " + solver.shipWithinDays(weights, 5));
        System.out.println("Prefix Jump Capacity (5 days): "
                + solver.shipWithinDaysPrefixJump(weights, 5));
        System.out.println("Daily Manifest: " + solver.buildDailyManifest(weights, 5));
        System.out.printf("Peak Utilization: %.2f%n", solver.peakLoadUtilization(weights, 5));
    }
}
