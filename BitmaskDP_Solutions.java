import java.util.*;

/**
 * Combined Master Java File: Bitmask DP & State Compression Series
 * Covers LC 847 (Shortest Path Visiting All Nodes), LC 698 (Partition K Equal Sum Subsets),
 * LC 1125 (Smallest Sufficient Team), LC 473 (Matchsticks to Square),
 * and LC 1879 (Minimum XOR Sum of Two Arrays).
 */
public class BitmaskDP_Solutions {

    // 1. LC 847: Shortest Path Visiting All Nodes
    public static int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n <= 1) return 0;
        int full = (1 << n) - 1;
        boolean[][] seen = new boolean[n][1 << n];
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            seen[i][1 << i] = true;
            q.offer(new int[]{i, 1 << i});
        }
        int steps = 0;
        while (!q.isEmpty()) {
            for (int sz = q.size(); sz > 0; sz--) {
                int[] cur = q.poll();
                if (cur[1] == full) return steps;
                for (int nxt : graph[cur[0]]) {
                    int nm = cur[1] | (1 << nxt);
                    if (nm == full) return steps + 1;
                    if (!seen[nxt][nm]) {
                        seen[nxt][nm] = true;
                        q.offer(new int[]{nxt, nm});
                    }
                }
            }
            steps++;
        }
        return -1;
    }

    // 2. LC 698: Partition to K Equal Sum Subsets
    public static boolean canPartitionKSubsets(int[] nums, int k) {
        int total = 0;
        for (int x : nums) total += x;
        if (total % k != 0) return false;
        int target = total / k, n = nums.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            int rem = target - (dp[mask] % target);
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && nums[i] <= rem) {
                    dp[mask | (1 << i)] = dp[mask] + nums[i];
                }
            }
        }
        return dp[(1 << n) - 1] == total;
    }

    // 3. LC 1125: Smallest Sufficient Team
    public static int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        int s = reqSkills.length, full = (1 << s) - 1;
        Map<String, Integer> id = new HashMap<>();
        for (int i = 0; i < s; i++) id.put(reqSkills[i], i);
        long[] dp = new long[1 << s];
        int[] size = new int[1 << s];
        Arrays.fill(size, Integer.MAX_VALUE / 2);
        size[0] = 0;
        for (int p = 0; p < people.size(); p++) {
            int pm = 0;
            for (String sk : people.get(p)) if (id.containsKey(sk)) pm |= (1 << id.get(sk));
            if (pm == 0) continue;
            for (int cur = full; cur >= 0; cur--) {
                int nxt = cur | pm;
                if (size[cur] + 1 < size[nxt]) {
                    size[nxt] = size[cur] + 1;
                    dp[nxt] = dp[cur] | (1L << p);
                }
            }
        }
        long bits = dp[full];
        int[] ans = new int[Long.bitCount(bits)];
        for (int p = 0, w = 0; p < people.size(); p++) {
            if ((bits & (1L << p)) != 0L) ans[w++] = p;
        }
        return ans;
    }

    // 4. LC 473: Matchsticks to Square
    public static boolean makesquare(int[] matchsticks) {
        long sum = 0;
        for (int x : matchsticks) sum += x;
        if (matchsticks.length < 4 || sum % 4 != 0) return false;
        int side = (int) (sum / 4), n = matchsticks.length;
        int[] dp = new int[1 << n];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            if (dp[mask] == -1) continue;
            for (int i = 0; i < n; i++) {
                if ((mask & (1 << i)) == 0 && dp[mask] + matchsticks[i] <= side) {
                    dp[mask | (1 << i)] = (dp[mask] + matchsticks[i]) % side;
                }
            }
        }
        return dp[(1 << n) - 1] == 0;
    }

    // 5. LC 1879: Minimum XOR Sum of Two Arrays
    public static int minimumXORSum(int[] nums1, int[] nums2) {
        int n = nums1.length, total = 1 << n;
        int[] dp = new int[total];
        Arrays.fill(dp, Integer.MAX_VALUE / 2);
        dp[0] = 0;
        for (int mask = 0; mask < total - 1; mask++) {
            int i = Integer.bitCount(mask);
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0) {
                    dp[mask | (1 << j)] = Math.min(
                            dp[mask | (1 << j)], dp[mask] + (nums1[i] ^ nums2[j]));
                }
            }
        }
        return dp[total - 1];
    }

    public static void main(String[] args) {
        System.out.println("Shortest Path All Nodes: "
                + shortestPathLength(new int[][]{{1, 2, 3}, {0}, {0}, {0}}));
        System.out.println("Partition 4 Subsets: "
                + canPartitionKSubsets(new int[]{4, 3, 2, 3, 5, 2, 1}, 4));
        System.out.println("Makesquare [1,1,2,2,2]: " + makesquare(new int[]{1, 1, 2, 2, 2}));
        System.out.println("Min XOR Sum: "
                + minimumXORSum(new int[]{1, 0, 3}, new int[]{5, 3, 4}));
    }
}
