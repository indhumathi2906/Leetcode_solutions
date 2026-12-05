package Window_P4_ContainerWithMostWater;

/**
 * LeetCode 11: Container With Most Water
 *
 * Given an integer array height of length n, find two lines that together with the x-axis
 * form a container holding the most water.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class Window_P4_ContainerWithMostWater {

    public int maxArea(int[] height) {
        if (height == null || height.length < 2) {
            return 0;
        }
        return maxAreaTwoPointers(height);
    }

    public int maxAreaTwoPointers(int[] height) {
        return 0;
    }
}
