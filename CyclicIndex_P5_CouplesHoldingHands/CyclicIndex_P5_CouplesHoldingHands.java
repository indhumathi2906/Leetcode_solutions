package CyclicIndex_P5_CouplesHoldingHands;

import java.util.*;

/**
 * LeetCode 765: Couples Holding Hands
 * Couples are pairs (0,1), (2,3), ..., (2N-2, 2N-1) seated in 2N seats.
 * Return the minimum number of swaps so every couple sits side by side.
 */
public class CyclicIndex_P5_CouplesHoldingHands {

    /**
     * Approach 1: Greedy Cyclic Index-Map Partner Swapping.
     * Partner of person `x` is always `x ^ 1`. Walks each sofa pair (2i, 2i+1)
     * and swaps `row[2i+1]` with `partner(row[2i])` in O(1) using `pos[]`.
     * Time Complexity: O(N), Space Complexity: O(N).
     */
    public int minSwapsCouples(int[] row) {
        if (row == null || row.length <= 2) return 0;
        int n = row.length;
        int[] arr = row.clone();
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[arr[i]] = i;
        }

        int swaps = 0;
        for (int i = 0; i < n; i += 2) {
            int person = arr[i];
            // XOR with 1 flips least-significant bit: 0<->1, 2<->3, 4<->5, ...
            int partner = person ^ 1;
            if (arr[i + 1] != partner) {
                swaps++;
                int partnerIdx = pos[partner];
                int displaced = arr[i + 1];

                arr[partnerIdx] = displaced;
                arr[i + 1] = partner;
                pos[displaced] = partnerIdx;
                pos[partner] = i + 1;
            }
        }
        return swaps;
    }

    /**
     * Approach 2: Union-Find Permutation Cycle Decomposition.
     * Each sofa connects couple (row[2i] / 2) and couple (row[2i+1] / 2).
     * A connected component of K couples requires exactly K - 1 swaps -> total = N - components.
     * Time Complexity: O(N * alpha(N)), Space Complexity: O(N).
     */
    public int minSwapsCouplesDSU(int[] row) {
        if (row == null || row.length <= 2) return 0;
        int couples = row.length / 2;
        int[] parent = new int[couples];
        for (int i = 0; i < couples; i++) parent[i] = i;

        int components = couples;
        for (int i = 0; i < row.length; i += 2) {
            int c1 = row[i] / 2;
            int c2 = row[i + 1] / 2;
            int r1 = find(parent, c1);
            int r2 = find(parent, c2);
            if (r1 != r2) {
                parent[r2] = r1;
                components--;
            }
        }
        // A k-couple permutation cycle requires k - 1 swaps; summing gives (totalCouples - cycleCount)
        return couples - components;
    }

    private int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    /**
     * Approach 3: DFS Connected Cycle Counter Over Couple Sofa Graph.
     */
    public int minSwapsCouplesCycleDFS(int[] row) {
        int couples = row.length / 2;
        int[][] adj = new int[couples][2];
        int[] deg = new int[couples];
        for (int i = 0; i < row.length; i += 2) {
            int a = row[i] / 2;
            int b = row[i + 1] / 2;
            adj[a][deg[a]++] = b;
            adj[b][deg[b]++] = a;
        }
        boolean[] visited = new boolean[couples];
        int cycles = 0;
        for (int i = 0; i < couples; i++) {
            if (!visited[i]) {
                cycles++;
                dfsCycle(i, adj, visited);
            }
        }
        return couples - cycles;
    }

    private void dfsCycle(int u, int[][] adj, boolean[] visited) {
        visited[u] = true;
        for (int v : adj[u]) {
            if (!visited[v]) dfsCycle(v, adj, visited);
        }
    }

    /**
     * Helper: Count how many couples are already sitting together before any swaps.
     */
    public int initiallyPairedCouples(int[] row) {
        int count = 0;
        for (int i = 0; i < row.length; i += 2) {
            if ((row[i] ^ 1) == row[i + 1]) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        CyclicIndex_P5_CouplesHoldingHands solver =
                new CyclicIndex_P5_CouplesHoldingHands();
        int[] row1 = {0, 2, 1, 3};
        int[] row2 = {2, 0, 5, 4, 3, 1};
        System.out.println("Greedy XOR Swaps (row1): " + solver.minSwapsCouples(row1));
        System.out.println("DSU Cycle Swaps (row2): " + solver.minSwapsCouplesDSU(row2));
        System.out.println("Cycle DFS Swaps (row2): " + solver.minSwapsCouplesCycleDFS(row2));
        System.out.println("Already Paired (row2): " + solver.initiallyPairedCouples(row2));
    }
}
