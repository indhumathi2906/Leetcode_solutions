package StringMatch_P4_LongestDuplicateSubstring;

import java.util.*;

/**
 * LeetCode 1044: Longest Duplicate Substring
 * Find any longest substring of s that appears at least twice (possibly overlapping).
 */
public class StringMatch_P4_LongestDuplicateSubstring {

    private static final long BASE = 31L;
    private static final long MOD = 1_000_000_007L;

    /**
     * Approach 1: Binary Search on Substring Length + Rabin-Karp Hash Buckets.
     * Expected Time: O(N log N), Space: O(N).
     */
    public String longestDupSubstring(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) nums[i] = s.charAt(i) - 'a' + 1;

        int lo = 1, hi = n - 1;
        int bestStart = -1, bestLen = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int foundStart = findDuplicateOfLength(s, nums, mid);
            if (foundStart != -1) {
                bestStart = foundStart;
                bestLen = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return bestStart == -1 ? "" : s.substring(bestStart, bestStart + bestLen);
    }

    private int findDuplicateOfLength(String s, int[] nums, int len) {
        long hash = 0L;
        long highestPow = 1L;
        for (int i = 0; i < len; i++) {
            hash = (hash * BASE + nums[i]) % MOD;
            if (i > 0) highestPow = (highestPow * BASE) % MOD;
        }

        Map<Long, List<Integer>> seen = new HashMap<>();
        seen.computeIfAbsent(hash, k -> new ArrayList<>()).add(0);

        for (int start = 1; start <= nums.length - len; start++) {
            long drop = (nums[start - 1] * highestPow) % MOD;
            hash = (hash - drop + MOD) % MOD;
            hash = (hash * BASE + nums[start + len - 1]) % MOD;

            List<Integer> candidates = seen.get(hash);
            if (candidates != null) {
                for (int prevStart : candidates) {
                    if (s.regionMatches(prevStart, s, start, len)) {
                        return start;
                    }
                }
                candidates.add(start);
            } else {
                List<Integer> list = new ArrayList<>(1);
                list.add(start);
                seen.put(hash, list);
            }
        }
        return -1;
    }
}
