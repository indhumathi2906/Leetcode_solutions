package DSU_P2_AccountsMerge;

import java.util.*;

/**
 * LeetCode 721: Accounts Merge
 * Merge accounts belonging to the same user whenever they share at least one email,
 * returning each account with its owner name followed by sorted unique emails.
 */
public class DSU_P2_AccountsMerge {

    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int[] parent, int[] size, int a, int b) {
        int ra = find(parent, a);
        int rb = find(parent, b);
        if (ra == rb) return;
        if (size[ra] < size[rb]) {
            parent[ra] = rb;
            size[rb] += size[ra];
        } else {
            parent[rb] = ra;
            size[ra] += size[rb];
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        return new ArrayList<>();
    }
}
