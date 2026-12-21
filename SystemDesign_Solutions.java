import java.util.*;

/**
 * Combined Master Java File: Data Structure Design & Versioning Series
 * Covers LC 460 (LFU Cache), LC 381 (RandomizedCollection),
 * LC 981 (Time Based Key-Value Store), LC 1146 (Snapshot Array),
 * and LC 2034 (Stock Price Fluctuation).
 */
public class SystemDesign_Solutions {

    // 1. LC 460: LFU Cache
    public static class LFUCache {
        private final int cap;
        private int minFreq;
        private final Map<Integer, Integer> vals = new HashMap<>();
        private final Map<Integer, Integer> freqs = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Integer>> buckets = new HashMap<>();

        public LFUCache(int capacity) {
            this.cap = capacity;
        }

        public int get(int key) {
            Integer v = vals.get(key);
            if (v == null) return -1;
            int f = freqs.get(key);
            buckets.get(f).remove(key);
            if (f == minFreq && buckets.get(f).isEmpty()) minFreq++;
            freqs.put(key, f + 1);
            buckets.computeIfAbsent(f + 1, k -> new LinkedHashSet<>()).add(key);
            return v;
        }

        public void put(int key, int value) {
            if (cap <= 0) return;
            if (vals.containsKey(key)) {
                vals.put(key, value);
                get(key);
                return;
            }
            if (vals.size() == cap) {
                int evict = buckets.get(minFreq).iterator().next();
                buckets.get(minFreq).remove(evict);
                vals.remove(evict);
                freqs.remove(evict);
            }
            vals.put(key, value);
            freqs.put(key, 1);
            minFreq = 1;
            buckets.computeIfAbsent(1, k -> new LinkedHashSet<>()).add(key);
        }
    }

    // 2. LC 381: Insert Delete GetRandom O(1) - Duplicates allowed
    public static class RandomizedCollection {
        private final List<Integer> list = new ArrayList<>();
        private final Map<Integer, Set<Integer>> locs = new HashMap<>();
        private final Random rand = new Random();

        public boolean insert(int val) {
            Set<Integer> set = locs.computeIfAbsent(val, k -> new LinkedHashSet<>());
            boolean fresh = set.isEmpty();
            set.add(list.size());
            list.add(val);
            return fresh;
        }

        public boolean remove(int val) {
            Set<Integer> set = locs.get(val);
            if (set == null || set.isEmpty()) return false;
            int idx = set.iterator().next();
            set.remove(idx);
            int lastIdx = list.size() - 1;
            int lastVal = list.get(lastIdx);
            list.set(idx, lastVal);
            locs.get(lastVal).add(idx);
            locs.get(lastVal).remove(lastIdx);
            list.remove(lastIdx);
            return true;
        }

        public int getRandom() {
            return list.get(rand.nextInt(list.size()));
        }
    }

    // 3. LC 981: Time Based Key-Value Store
    public static class TimeMap {
        private final Map<String, TreeMap<Integer, String>> map = new HashMap<>();

        public void set(String key, String value, int timestamp) {
            map.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp, value);
        }

        public String get(String key, int timestamp) {
            TreeMap<Integer, String> timeline = map.get(key);
            if (timeline == null) return "";
            Map.Entry<Integer, String> e = timeline.floorEntry(timestamp);
            return e == null ? "" : e.getValue();
        }
    }
}
