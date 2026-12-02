package Graph_P3_CloneGraph;

import java.util.ArrayList;
import java.util.List;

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

    public Node cloneGraphDFS(Node node) {
        return null;
    }
}
