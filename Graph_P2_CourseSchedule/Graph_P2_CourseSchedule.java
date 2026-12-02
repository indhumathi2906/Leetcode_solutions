package Graph_P2_CourseSchedule;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 207: Course Schedule
 *
 * Determine if it is possible to finish all numCourses courses given prerequisite pairs.
 * Equivalent to detecting whether a directed graph contains a cycle.
 *
 * Time Complexity: O(V + E)
 * Space Complexity: O(V + E)
 */
public class Graph_P2_CourseSchedule {

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if (numCourses <= 1 || prerequisites == null || prerequisites.length == 0) {
            return true;
        }
        return canFinishBFS(numCourses, prerequisites);
    }

    // Approach 1: Kahn's BFS topological sort processes zero-indegree prerequisites first
    public boolean canFinishBFS(int numCourses, int[][] prerequisites) {
        return getCourseOrder(numCourses, prerequisites).length == numCourses;
    }

    public int[] getCourseOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = buildAdjacencyList(numCourses, prerequisites);
        int[] indegree = new int[numCourses];
        for (int[] edge : prerequisites) {
            indegree[edge[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            for (int next : adj.get(course)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }
        return idx == numCourses ? order : new int[0];
    }

    // Approach 2: DFS 3-color state array (0 = unvisited, 1 = visiting, 2 = visited/safe)
    public boolean canFinishDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = buildAdjacencyList(numCourses, prerequisites);
        int[] state = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycle(i, adj, state)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasCycle(int node, List<List<Integer>> adj, int[] state) {
        state[node] = 1; // Mark node on active recursion stack
        for (int next : adj.get(node)) {
            if (state[next] == 1) return true; // Back-edge indicates a directed cycle
            if (state[next] == 0 && hasCycle(next, adj, state)) return true;
        }
        state[node] = 2; // All outgoing dependencies verified cycle-free
        return false;
    }

    private List<List<Integer>> buildAdjacencyList(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : prerequisites) {
            adj.get(edge[1]).add(edge[0]);
        }
        return adj;
    }

    public static void main(String[] args) {
        Graph_P2_CourseSchedule solver = new Graph_P2_CourseSchedule();
        System.out.println("Test 1 BFS (DAG):   " + solver.canFinishBFS(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}));
        System.out.println("Test 1 Order:       " + Arrays.toString(solver.getCourseOrder(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}})));
        System.out.println("Test 2 DFS (Cycle): " + solver.canFinishDFS(2, new int[][]{{1, 0}, {0, 1}}));
        System.out.println("Test 3 No Prereqs:  " + solver.canFinish(3, new int[][]{}));
    }
}
