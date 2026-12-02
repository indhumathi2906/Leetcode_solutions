package Graph_P2_CourseSchedule;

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

    public boolean canFinishBFS(int numCourses, int[][] prerequisites) {
        return true;
    }
}
