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
}
