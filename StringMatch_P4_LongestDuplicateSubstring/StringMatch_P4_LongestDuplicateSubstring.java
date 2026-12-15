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
                    // Verify exact substring equality to eliminate birthday-paradox false positives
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

    /**
     * Approach 2: Double-Hash Binary Search (Collision-Resistant 64-bit Key).
     */
    public String longestDupSubstringDoubleHash(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        int lo = 1, hi = n - 1;
        int bestIdx = -1, bestLen = 0;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int hit = searchDoubleHash(s, mid);
            if (hit != -1) {
                bestIdx = hit;
                bestLen = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return bestIdx == -1 ? "" : s.substring(bestIdx, bestIdx + bestLen);
    }

    private int searchDoubleHash(String s, int len) {
        final long b1 = 31L, m1 = 1_000_000_007L;
        final long b2 = 37L, m2 = 1_000_000_009L;
        long h1 = 0L, h2 = 0L, p1 = 1L, p2 = 1L;
        for (int i = 0; i < len; i++) {
            int c = s.charAt(i) - 'a' + 1;
            h1 = (h1 * b1 + c) % m1;
            h2 = (h2 * b2 + c) % m2;
            if (i > 0) {
                p1 = (p1 * b1) % m1;
                p2 = (p2 * b2) % m2;
            }
        }
        Set<Long> seen = new HashSet<>();
        seen.add((h1 << 32) ^ h2);

        for (int start = 1; start <= s.length() - len; start++) {
            int out = s.charAt(start - 1) - 'a' + 1;
            int in = s.charAt(start + len - 1) - 'a' + 1;
            h1 = ((h1 - (out * p1) % m1 + m1) * b1 + in) % m1;
            h2 = ((h2 - (out * p2) % m2 + m2) * b2 + in) % m2;
            // Combine two independent modulo hashes into one 64-bit fingerprint
            long packed = (h1 << 32) ^ h2;
            if (!seen.add(packed)) {
                return start;
            }
        }
        return -1;
    }

    /**
     * Approach 3: Suffix Array + Kasai LCP Comparison Baseline (Deterministic O(N log^2 N)).
     */
    public String longestDupSubstringSuffixSort(String s) {
        if (s == null || s.length() <= 1) return "";
        int n = s.length();
        String[] suffixes = new String[n];
        for (int i = 0; i < n; i++) suffixes[i] = s.substring(i);
        Arrays.sort(suffixes);

        String best = "";
        for (int i = 1; i < n; i++) {
            int lcp = commonPrefixLen(suffixes[i - 1], suffixes[i]);
            if (lcp > best.length()) {
                best = suffixes[i].substring(0, lcp);
            }
        }
        return best;
    }

    private int commonPrefixLen(String a, String b) {
        int limit = Math.min(a.length(), b.length());
        int i = 0;
        while (i < limit && a.charAt(i) == b.charAt(i)) i++;
        return i;
    }

    /**
     * Helper: Check if a duplicate substring of at least `minLen` exists.
     */
    public boolean hasDuplicateAtLeast(String s, int minLen) {
        if (minLen <= 0) return true;
        if (s == null || minLen >= s.length()) return false;
        int[] nums = new int[s.length()];
        for (int i = 0; i < s.length(); i++) nums[i] = s.charAt(i) - 'a' + 1;
        return findDuplicateOfLength(s, nums, minLen) != -1;
    }

    public static void main(String[] args) {
        StringMatch_P4_LongestDuplicateSubstring solver =
                new StringMatch_P4_LongestDuplicateSubstring();
        System.out.println("Rolling Hash ('banana'): " + solver.longestDupSubstring("banana"));
        System.out.println("Double Hash ('banana'): "
                + solver.longestDupSubstringDoubleHash("banana"));
        System.out.println("Suffix Sort ('mississippi'): "
                + solver.longestDupSubstringSuffixSort("mississippi"));
        System.out.println("Has dup >= 3 in 'banana': "
                + solver.hasDuplicateAtLeast("banana", 3));
    }
}
