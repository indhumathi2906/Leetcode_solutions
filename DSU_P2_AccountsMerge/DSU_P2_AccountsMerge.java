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

    /**
     * Approach 1: Index-Based Disjoint Set Union by Email Ownership.
     * Time Complexity: O(E log E), where E is total emails across accounts.
     */
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        int[] parent = new int[n];
        int[] size = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        Map<String, Integer> emailToAccount = new HashMap<>();
        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);
            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);
                Integer prevAcc = emailToAccount.putIfAbsent(email, i);
                if (prevAcc != null) {
                    union(parent, size, i, prevAcc);
                }
            }
        }

        Map<Integer, TreeSet<String>> grouped = new HashMap<>();
        for (Map.Entry<String, Integer> entry : emailToAccount.entrySet()) {
            int root = find(parent, entry.getValue());
            grouped.computeIfAbsent(root, k -> new TreeSet<>()).add(entry.getKey());
        }

        List<List<String>> merged = new ArrayList<>();
        for (Map.Entry<Integer, TreeSet<String>> entry : grouped.entrySet()) {
            List<String> row = new ArrayList<>();
            row.add(accounts.get(entry.getKey()).get(0));
            row.addAll(entry.getValue());
            merged.add(row);
        }
        return merged;
    }
}
