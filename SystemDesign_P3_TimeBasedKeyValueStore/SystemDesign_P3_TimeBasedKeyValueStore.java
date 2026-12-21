package SystemDesign_P3_TimeBasedKeyValueStore;

import java.util.*;

/**
 * LeetCode 981: Time Based Key-Value Store (TimeMap)
 * Store multiple values for the same key at strictly increasing timestamps
 * and retrieve the value at the largest timestamp <= target timestamp.
 */
public class SystemDesign_P3_TimeBasedKeyValueStore {

    private static class Entry {
        final int timestamp;
        final String value;

        Entry(int timestamp, String value) {
            this.timestamp = timestamp;
            this.value = value;
        }
    }

    private final Map<String, List<Entry>> store = new HashMap<>();

    public SystemDesign_P3_TimeBasedKeyValueStore() {
    }

    /**
     * Approach 1: Append-Only ArrayList + Upper-Bound Binary Search.
     * Exploits strictly increasing timestamps on `set`: O(1) set, O(log N) get.
     */
    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> entries = store.get(key);
        if (entries == null || entries.isEmpty() || entries.get(0).timestamp > timestamp) {
            return "";
        }
        int lo = 0;
        int hi = entries.size() - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo + 1) / 2;
            if (entries.get(mid).timestamp <= timestamp) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return entries.get(lo).value;
    }
}
