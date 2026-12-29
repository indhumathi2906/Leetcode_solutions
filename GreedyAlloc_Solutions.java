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

    // 4. LC 502: IPO
    public static int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;
        int[][] p = new int[n][2];
        for (int i = 0; i < n; i++) {
            p[i][0] = capital[i];
            p[i][1] = profits[i];
        }
        Arrays.sort(p, Comparator.comparingInt(a -> a[0]));
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int ptr = 0, cap = w;
        for (int i = 0; i < Math.min(k, n); i++) {
            while (ptr < n && p[ptr][0] <= cap) pq.offer(p[ptr++][1]);
            if (pq.isEmpty()) break;
            cap += pq.poll();
        }
        return cap;
    }

    // 5. LC 857: Minimum Cost to Hire K Workers
    public static double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        Integer[] ord = new Integer[n];
        for (int i = 0; i < n; i++) ord[i] = i;
        Arrays.sort(ord, (a, b) -> Long.compare(
                (long) wage[a] * quality[b], (long) wage[b] * quality[a]));
        PriorityQueue<Integer> maxQ = new PriorityQueue<>(Collections.reverseOrder());
        long sumQ = 0;
        double minCost = Double.MAX_VALUE;
        for (int i : ord) {
            maxQ.offer(quality[i]);
            sumQ += quality[i];
            if (maxQ.size() > k) sumQ -= maxQ.poll();
            if (maxQ.size() == k) {
                minCost = Math.min(minCost, sumQ * ((double) wage[i] / quality[i]));
            }
        }
        return minCost;
    }

    public static void main(String[] args) {
        System.out.println("Task Scheduler: " + leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2));
        System.out.println("Candy [1,0,2]: " + candy(new int[]{1, 0, 2}));
        System.out.println("Reorganize ('aab'): " + reorganizeString("aab"));
        System.out.println("IPO Max Cap: "
                + findMaximizedCapital(2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1}));
        System.out.printf("Min Cost Workers: %.5f%n",
                mincostToHireWorkers(new int[]{10, 20, 5}, new int[]{70, 50, 30}, 2));
    }
}
