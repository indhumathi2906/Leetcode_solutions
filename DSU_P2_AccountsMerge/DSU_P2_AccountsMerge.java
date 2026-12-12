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
            // Path halving keeps repeated find() lookups nearly constant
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
                // First owner claims the email; subsequent owners merge into that account's set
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

    /**
     * Approach 2: Email Graph + DFS Connected Components.
     * Time Complexity: O(E log E), Space Complexity: O(E).
     */
    public List<List<String>> accountsMergeDFS(List<List<String>> accounts) {
        Map<String, List<String>> graph = new HashMap<>();
        Map<String, String> emailToName = new HashMap<>();

        for (List<String> acc : accounts) {
            String name = acc.get(0);
            String firstEmail = acc.get(1);
            emailToName.put(firstEmail, name);
            graph.computeIfAbsent(firstEmail, k -> new ArrayList<>());
            for (int i = 2; i < acc.size(); i++) {
                String email = acc.get(i);
                emailToName.put(email, name);
                graph.computeIfAbsent(firstEmail, k -> new ArrayList<>()).add(email);
                graph.computeIfAbsent(email, k -> new ArrayList<>()).add(firstEmail);
            }
        }

        Set<String> visited = new HashSet<>();
        List<List<String>> result = new ArrayList<>();
        for (String email : emailToName.keySet()) {
            if (!visited.contains(email)) {
                List<String> component = new ArrayList<>();
                dfsCollect(graph, email, visited, component);
                Collections.sort(component);
                component.add(0, emailToName.get(email));
                result.add(component);
            }
        }
        return result;
    }

    private void dfsCollect(
            Map<String, List<String>> graph,
            String curr,
            Set<String> visited,
            List<String> component) {
        visited.add(curr);
        component.add(curr);
        for (String next : graph.getOrDefault(curr, Collections.emptyList())) {
            if (!visited.contains(next)) {
                dfsCollect(graph, next, visited, component);
            }
        }
    }

    /**
     * Approach 3: Iterative BFS Connected Component Merge.
     */
    public List<List<String>> accountsMergeBFS(List<List<String>> accounts) {
        Map<String, List<String>> adj = new HashMap<>();
        Map<String, String> owner = new HashMap<>();
        for (List<String> acc : accounts) {
            String name = acc.get(0);
            String anchor = acc.get(1);
            owner.put(anchor, name);
            adj.computeIfAbsent(anchor, k -> new ArrayList<>());
            for (int i = 2; i < acc.size(); i++) {
                String mail = acc.get(i);
                owner.put(mail, name);
                adj.get(anchor).add(mail);
                adj.computeIfAbsent(mail, k -> new ArrayList<>()).add(anchor);
            }
        }

        Set<String> seen = new HashSet<>();
        List<List<String>> merged = new ArrayList<>();
        for (String email : owner.keySet()) {
            if (seen.add(email)) {
                List<String> emails = new ArrayList<>();
                Deque<String> q = new ArrayDeque<>();
                q.offer(email);
                while (!q.isEmpty()) {
                    String cur = q.poll();
                    emails.add(cur);
                    for (String nxt : adj.getOrDefault(cur, Collections.emptyList())) {
                        if (seen.add(nxt)) q.offer(nxt);
                    }
                }
                Collections.sort(emails);
                emails.add(0, owner.get(email));
                merged.add(emails);
            }
        }
        return merged;
    }

    /**
     * Helper: Sort merged accounts deterministically by owner then first email for testing.
     */
    public List<List<String>> canonicalize(List<List<String>> merged) {
        List<List<String>> copy = new ArrayList<>(merged);
        copy.sort(Comparator.comparing((List<String> l) -> l.get(0))
                .thenComparing(l -> l.size() > 1 ? l.get(1) : ""));
        return copy;
    }

    public static void main(String[] args) {
        DSU_P2_AccountsMerge solver = new DSU_P2_AccountsMerge();
        List<List<String>> accounts = Arrays.asList(
            Arrays.asList("John", "johnsmith@mail.com", "john_newyork@mail.com"),
            Arrays.asList("John", "johnsmith@mail.com", "john00@mail.com"),
            Arrays.asList("Mary", "mary@mail.com"),
            Arrays.asList("John", "johnnybravo@mail.com")
        );
        System.out.println("DSU Merge: " + solver.canonicalize(solver.accountsMerge(accounts)));
        System.out.println("DFS Merge: " + solver.canonicalize(solver.accountsMergeDFS(accounts)));
        System.out.println("BFS Merge: " + solver.canonicalize(solver.accountsMergeBFS(accounts)));
    }
}
