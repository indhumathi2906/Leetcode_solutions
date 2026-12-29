import java.util.*;

/**
 * Combined Master Java File: Greedy Scheduling & Dual-Heap Allocation Series
 * Covers LC 621 (Task Scheduler), LC 135 (Candy), LC 767 (Reorganize String),
 * LC 502 (IPO), and LC 857 (Minimum Cost to Hire K Workers).
 */
public class GreedyAlloc_Solutions {

    // 1. LC 621: Task Scheduler
    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int maxF = 0, maxCount = 0;
        for (char c : tasks) maxF = Math.max(maxF, ++freq[c - 'A']);
        for (int f : freq) if (f == maxF) maxCount++;
        return Math.max(tasks.length, (maxF - 1) * (n + 1) + maxCount);
    }

    // 2. LC 135: Candy
    public static int candy(int[] ratings) {
        int n = ratings.length;
        int[] c = new int[n];
        Arrays.fill(c, 1);
        for (int i = 1; i < n; i++) if (ratings[i] > ratings[i - 1]) c[i] = c[i - 1] + 1;
        int sum = c[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) c[i] = Math.max(c[i], c[i + 1] + 1);
            sum += c[i];
        }
        return sum;
    }

    // 3. LC 767: Reorganize String
    public static String reorganizeString(String s) {
        int n = s.length(), maxF = 0, maxC = 0;
        int[] freq = new int[26];
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            if (++freq[c] > maxF) {
                maxF = freq[c];
                maxC = c;
            }
        }
        if (maxF > (n + 1) / 2) return "";
        char[] res = new char[n];
        int idx = 0;
        while (freq[maxC]-- > 0) {
            res[idx] = (char) ('a' + maxC);
            idx += 2;
        }
        for (int c = 0; c < 26; c++) {
            while (freq[c]-- > 0) {
                if (idx >= n) idx = 1;
                res[idx] = (char) ('a' + c);
                idx += 2;
            }
        }
        return new String(res);
    }
}
