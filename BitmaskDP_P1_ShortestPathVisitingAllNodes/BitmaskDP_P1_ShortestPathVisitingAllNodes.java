package BitmaskDP_P1_ShortestPathVisitingAllNodes;

import java.util.*;

/**
 * LeetCode 847: Shortest Path Visiting All Nodes
 * Find the length of the shortest path that visits every node in a connected undirected graph,
 * where nodes and edges may be revisited.
 */
public class BitmaskDP_P1_ShortestPathVisitingAllNodes {

    public int shortestPathLength(int[][] graph) {
        if (graph == null || graph.length <= 1) {
            return 0;
        }
        int n = graph.length;
        int fullMask = (1 << n) - 1;
        return fullMask == 0 ? 0 : 0;
    }
}
