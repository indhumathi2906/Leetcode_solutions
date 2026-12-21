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

    public void set(String key, String value, int timestamp) {
        store.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        return "";
    }
}
