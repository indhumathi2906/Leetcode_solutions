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
        // Fast-path out before binary search if no write exists at or before target timestamp
        if (entries == null || entries.isEmpty() || entries.get(0).timestamp > timestamp) {
            return "";
        }
        int lo = 0;
        int hi = entries.size() - 1;
        while (lo < hi) {
            // Upper-bias midpoint converges to rightmost entry <= timestamp
            int mid = lo + (hi - lo + 1) / 2;
            if (entries.get(mid).timestamp <= timestamp) {
                lo = mid;
            } else {
                hi = mid - 1;
            }
        }
        return entries.get(lo).value;
    }

    /**
     * Approach 2: TreeMap Version Store Supporting Out-of-Order Timestamp Writes.
     * O(log N) set and O(log N) floorEntry lookup.
     */
    public static class OutOfOrderTimeMap {
        private final Map<String, TreeMap<Integer, String>> map = new HashMap<>();

        public void set(String key, String value, int timestamp) {
            map.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
        }

        public String get(String key, int timestamp) {
            TreeMap<Integer, String> timeline = map.get(key);
            if (timeline == null) return "";
            Map.Entry<Integer, String> entry = timeline.floorEntry(timestamp);
            return entry == null ? "" : entry.getValue();
        }
    }

    /**
     * Helper: Return all values recorded for `key` within inclusive timestamp window [t1, t2].
     */
    public List<String> getRange(String key, int t1, int t2) {
        List<String> out = new ArrayList<>();
        List<Entry> entries = store.get(key);
        if (entries == null || t1 > t2) return out;
        int lo = 0, hi = entries.size();
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (entries.get(mid).timestamp < t1) lo = mid + 1;
            else hi = mid;
        }
        for (int i = lo; i < entries.size() && entries.get(i).timestamp <= t2; i++) {
            out.add(entries.get(i).value);
        }
        return out;
    }

    /**
     * Helper: Return total recorded version entries across all keys.
     */
    public int totalVersions() {
        int sum = 0;
        for (List<Entry> list : store.values()) sum += list.size();
        return sum;
    }

    public static void main(String[] args) {
        SystemDesign_P3_TimeBasedKeyValueStore timeMap =
                new SystemDesign_P3_TimeBasedKeyValueStore();
        OutOfOrderTimeMap treeTimeMap = new OutOfOrderTimeMap();
        timeMap.set("foo", "bar", 1);
        treeTimeMap.set("foo", "bar", 1);
        System.out.println("get(foo, 1): " + timeMap.get("foo", 1));
        System.out.println("get(foo, 3): " + timeMap.get("foo", 3)
                + " / " + treeTimeMap.get("foo", 3));
        timeMap.set("foo", "bar2", 4);
        System.out.println("get(foo, 4): " + timeMap.get("foo", 4));
        System.out.println("Range [1, 4]: " + timeMap.getRange("foo", 1, 4)
                + ", versions=" + timeMap.totalVersions());
    }
}
