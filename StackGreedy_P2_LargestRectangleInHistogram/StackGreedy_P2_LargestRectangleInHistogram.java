package StackGreedy_P2_LargestRectangleInHistogram;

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

    public int largestRectangleSinglePass(int[] heights) {
        return 0;
    }
}
