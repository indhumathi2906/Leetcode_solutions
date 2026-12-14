package RangeQuery_P3_RangeModule;

import java.util.*;

/**
 * LeetCode 715: Range Module
 * Track half-open ranges [left, right) with addRange, queryRange, and removeRange.
 */
public class RangeQuery_P3_RangeModule {

    private final TreeMap<Integer, Integer> intervals = new TreeMap<>();

    public RangeQuery_P3_RangeModule() {
    }

    public void addRange(int left, int right) {
        if (left >= right) return;
    }

    public boolean queryRange(int left, int right) {
        if (left >= right) return true;
        return false;
    }

    public void removeRange(int left, int right) {
        if (left >= right) return;
    }
}
