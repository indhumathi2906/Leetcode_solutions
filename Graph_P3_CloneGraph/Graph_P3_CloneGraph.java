package Graph_P3_CloneGraph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * LeetCode 133: Clone Graph
 *
 * Given a reference of a node in a connected undirected graph,
 * return a deep copy (clone) of the graph.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V) for visited map and traversal stack/queue
 */
public class Graph_P3_CloneGraph {

    public static class Node {
        public int val;
        public List<Node> neighbors;

        public Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }
        return cloneGraphDFS(node);
    }

    // Approach 1: DFS with original-to-clone map prevents infinite recursion on undirected cycles
    public Node cloneGraphDFS(Node node) {
        if (node == null) return null;
        return dfs(node, new HashMap<>());
    }

    private Node dfs(Node node, Map<Node, Node> visited) {
        if (visited.containsKey(node)) {
            return visited.get(node);
        }
        Node copy = new Node(node.val);
        // Register clone before recursing into neighbors to break cycles
        visited.put(node, copy);
        for (Node neighbor : node.neighbors) {
            copy.neighbors.add(dfs(neighbor, visited));
        }
        return copy;
    }

    // Approach 2: Iterative BFS clones nodes upon discovery and wires edges level-by-level
    public Node cloneGraphBFS(Node node) {
        if (node == null) return null;
        Map<Node, Node> visited = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        visited.put(node, new Node(node.val));
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            for (Node neighbor : curr.neighbors) {
                if (!visited.containsKey(neighbor)) {
                    visited.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }
                visited.get(curr).neighbors.add(visited.get(neighbor));
            }
        }
        return visited.get(node);
    }

    public int countNodes(Node start) {
        if (start == null) return 0;
        Set<Node> seen = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        seen.add(start);
        queue.offer(start);
        while (!queue.isEmpty()) {
            Node curr = queue.poll();
            for (Node next : curr.neighbors) {
                if (seen.add(next)) {
                    queue.offer(next);
                }
            }
        }
        return seen.size();
    }

    public static void main(String[] args) {
        Graph_P3_CloneGraph solver = new Graph_P3_CloneGraph();
        Node n1 = new Node(1);
        Node n2 = new Node(2);
        Node n3 = new Node(3);
        Node n4 = new Node(4);
        n1.neighbors.addAll(Arrays.asList(n2, n4));
        n2.neighbors.addAll(Arrays.asList(n1, n3));
        n3.neighbors.addAll(Arrays.asList(n2, n4));
        n4.neighbors.addAll(Arrays.asList(n1, n3));

        Node dfsCopy = solver.cloneGraphDFS(n1);
        Node bfsCopy = solver.cloneGraphBFS(n1);
        System.out.println("DFS clone distinct ref: " + (dfsCopy != n1) + ", nodes: " + solver.countNodes(dfsCopy));
        System.out.println("BFS clone distinct ref: " + (bfsCopy != n1) + ", nodes: " + solver.countNodes(bfsCopy));
        System.out.println("Null graph clone:       " + solver.cloneGraph(null));
    }
}
