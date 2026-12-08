package StackGreedy_P2_LargestRectangleInHistogram;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 84: Largest Rectangle in Histogram
 *
 * Given an array of integers heights representing the histogram's bar heights
 * where the width of each bar is 1, return the area of the largest rectangle.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */
public class StackGreedy_P2_LargestRectangleInHistogram {

    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        return largestRectangleSinglePass(heights);
    }

    // Approach 1: Append virtual height-0 bar at i == n to flush all remaining stack bars
    public int largestRectangleSinglePass(int[] heights) {
        int n = heights.length;
        Deque<Integer> stack = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {
            int currHeight = (i == n) ? 0 : heights[i];
            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int h = heights[stack.pop()];
                // Bar under popped element is the nearest strictly shorter bar on the left
                int width = stack.isEmpty() ? i : (i - stack.peek() - 1);
                maxArea = Math.max(maxArea, h * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    // Approach 2: Precompute nearest strictly smaller left/right indices via pointer jumping
    public int largestRectangleBoundaryArrays(int[] heights) {
        int n = heights.length;
        int[] lessLeft = new int[n];
        int[] lessRight = new int[n];

        lessLeft[0] = -1;
        for (int i = 1; i < n; i++) {
            int p = i - 1;
            while (p >= 0 && heights[p] >= heights[i]) {
                p = lessLeft[p];
            }
            lessLeft[i] = p;
        }

        lessRight[n - 1] = n;
        for (int i = n - 2; i >= 0; i--) {
            int p = i + 1;
            while (p < n && heights[p] >= heights[i]) {
                p = lessRight[p];
            }
            lessRight[i] = p;
        }

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            maxArea = Math.max(maxArea, heights[i] * (lessRight[i] - lessLeft[i] - 1));
        }
        return maxArea;
    }

    public int maximalRectangleInMatrix(char[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) return 0;
        int[] heights = new int[matrix[0].length];
        int best = 0;
        for (char[] row : matrix) {
            for (int c = 0; c < row.length; c++) {
                heights[c] = (row[c] == '1') ? heights[c] + 1 : 0;
            }
            best = Math.max(best, largestRectangleSinglePass(heights));
        }
        return best;
    }

    public static void main(String[] args) {
        StackGreedy_P2_LargestRectangleInHistogram solver = new StackGreedy_P2_LargestRectangleInHistogram();
        int[] heights1 = {2, 1, 5, 6, 2, 3};
        int[] heights2 = {2, 4};
        System.out.println("Test 1 Single-Pass: " + solver.largestRectangleSinglePass(heights1));
        System.out.println("Test 1 Boundary:    " + solver.largestRectangleBoundaryArrays(heights1));
        System.out.println("Test 2 Pair:        " + solver.largestRectangleArea(heights2));
    }
}
