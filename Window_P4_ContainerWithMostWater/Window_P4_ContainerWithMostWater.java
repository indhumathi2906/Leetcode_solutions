package Window_P4_ContainerWithMostWater;

import java.util.Arrays;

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

    // Approach 1: Advancing the taller pointer can never increase area because width shrinks
    public int maxAreaTwoPointers(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int bestArea = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            bestArea = Math.max(bestArea, h * (right - left));
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }
        return bestArea;
    }

    // Approach 2: Skip consecutive lines no taller than current bottleneck minH
    public int maxAreaPruned(int[] height) {
        if (height == null || height.length < 2) return 0;
        int left = 0;
        int right = height.length - 1;
        int bestArea = 0;

        while (left < right) {
            int minH = Math.min(height[left], height[right]);
            bestArea = Math.max(bestArea, minH * (right - left));
            while (left < right && height[left] <= minH) left++;
            while (left < right && height[right] <= minH) right--;
        }
        return bestArea;
    }

    public int[] maxAreaIndices(int[] height) {
        if (height == null || height.length < 2) return new int[]{-1, -1};
        int left = 0, right = height.length - 1;
        int bestArea = -1;
        int bestLeft = 0, bestRight = 0;

        while (left < right) {
            int h = Math.min(height[left], height[right]);
            int area = h * (right - left);
            if (area > bestArea) {
                bestArea = area;
                bestLeft = left;
                bestRight = right;
            }
            if (height[left] < height[right]) left++;
            else right--;
        }
        return new int[]{bestLeft, bestRight};
    }

    public static void main(String[] args) {
        Window_P4_ContainerWithMostWater solver = new Window_P4_ContainerWithMostWater();
        int[] heights1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int[] heights2 = {1, 1};
        System.out.println("Test 1 Two Pointers: " + solver.maxAreaTwoPointers(heights1));
        System.out.println("Test 1 Pruned:       " + solver.maxAreaPruned(heights1));
        System.out.println("Test 1 Best Indices: " + Arrays.toString(solver.maxAreaIndices(heights1)));
        System.out.println("Test 2 Unit Width:   " + solver.maxArea(heights2));
    }
}
