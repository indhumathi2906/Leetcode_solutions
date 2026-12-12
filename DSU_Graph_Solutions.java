import java.util.*;

/**
 * Combined Master Java File: Union-Find & Advanced Graph Series
 * Covers LC 684 (Redundant Connection), LC 721 (Accounts Merge),
 * LC 1584 (Min Cost to Connect All Points), LC 778 (Swim in Rising Water),
 * and LC 787 (Cheapest Flights Within K Stops).
 */
public class DSU_Graph_Solutions {

    private static int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    // 1. LC 684: Redundant Connection
    public static int[] findRedundantConnection(int[][] edges) {
        int[] parent = new int[edges.length + 1];
        for (int i = 0; i < parent.length; i++) parent[i] = i;
        for (int[] e : edges) {
            int ra = find(parent, e[0]);
            int rb = find(parent, e[1]);
            if (ra == rb) return e;
            parent[rb] = ra;
        }
        return new int[0];
    }

    // 2. LC 721: Accounts Merge
    public static List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        Map<String, Integer> owner = new HashMap<>();
        for (int i = 0; i < n; i++) {
            for (int j = 1; j < accounts.get(i).size(); j++) {
                String mail = accounts.get(i).get(j);
                Integer prev = owner.putIfAbsent(mail, i);
                if (prev != null) {
                    int ra = find(parent, i);
                    int rb = find(parent, prev);
                    if (ra != rb) parent[rb] = ra;
                }
            }
        }
        Map<Integer, TreeSet<String>> groups = new HashMap<>();
        for (Map.Entry<String, Integer> entry : owner.entrySet()) {
            groups.computeIfAbsent(find(parent, entry.getValue()), k -> new TreeSet<>())
                    .add(entry.getKey());
        }
        List<List<String>> res = new ArrayList<>();
        for (Map.Entry<Integer, TreeSet<String>> e : groups.entrySet()) {
            List<String> row = new ArrayList<>();
            row.add(accounts.get(e.getKey()).get(0));
            row.addAll(e.getValue());
            res.add(row);
        }
        return res;
    }

    // 3. LC 1584: Min Cost to Connect All Points (Prim's O(N^2))
    public static int minCostConnectPoints(int[][] points) {
        int n = points.length;
        int[] minDist = new int[n];
        boolean[] used = new boolean[n];
        Arrays.fill(minDist, Integer.MAX_VALUE);
        minDist[0] = 0;
        int cost = 0;
        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!used[j] && (u == -1 || minDist[j] < minDist[u])) u = j;
            }
            used[u] = true;
            cost += minDist[u];
            for (int v = 0; v < n; v++) {
                if (!used[v]) {
                    int d = Math.abs(points[u][0] - points[v][0])
                            + Math.abs(points[u][1] - points[v][1]);
                    if (d < minDist[v]) minDist[v] = d;
                }
            }
        }
        return cost;
    }

    // 4. LC 778: Swim in Rising Water
    public static int swimInWater(int[][] grid) {
        int n = grid.length;
        boolean[][] seen = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{grid[0][0], 0, 0});
        seen[0][0] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int maxT = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            maxT = Math.max(maxT, cur[0]);
            if (cur[1] == n - 1 && cur[2] == n - 1) return maxT;
            for (int[] d : dirs) {
                int nr = cur[1] + d[0], nc = cur[2] + d[1];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !seen[nr][nc]) {
                    seen[nr][nc] = true;
                    pq.offer(new int[]{grid[nr][nc], nr, nc});
                }
            }
        }
        return -1;
    }

    // 5. LC 787: Cheapest Flights Within K Stops
    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        final int inf = Integer.MAX_VALUE / 2;
        int[] dist = new int[n];
        Arrays.fill(dist, inf);
        dist[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] next = Arrays.copyOf(dist, n);
            for (int[] f : flights) {
                if (dist[f[0]] < inf && dist[f[0]] + f[2] < next[f[1]]) {
                    next[f[1]] = dist[f[0]] + f[2];
                }
            }
            dist = next;
        }
        return dist[dst] >= inf ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        System.out.println("Redundant Edge: "
                + Arrays.toString(findRedundantConnection(new int[][]{{1, 2}, {1, 3}, {2, 3}})));
        System.out.println("MST Cost: "
                + minCostConnectPoints(new int[][]{{0, 0}, {2, 2}, {3, 10}, {5, 2}, {7, 0}}));
        System.out.println("Swim Time: " + swimInWater(new int[][]{{0, 2}, {1, 3}}));
        System.out.println("Cheapest Flight: " + findCheapestPrice(
                3, new int[][]{{0, 1, 100}, {1, 2, 100}, {0, 2, 500}}, 0, 2, 1));
    }
}
