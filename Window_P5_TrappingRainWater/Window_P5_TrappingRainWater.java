package Window_P5_TrappingRainWater;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 42: Trapping Rain Water
 *
 * Given n non-negative integers representing an elevation map where the width of each bar is 1,
 * compute how much water it can trap after raining.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1) two pointers / O(N) prefix-suffix & stack
 */
public class Window_P5_TrappingRainWater {

    public int trap(int[] height) {
        if (height == null || height.length < 3) {
            return 0;
        }
        return trapTwoPointers(height);
    }

    // Approach 1: Shorter side guarantees water level at that pointer without knowing full opposite side
    public int trapTwoPointers(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int leftMax = 0;
        int rightMax = 0;
        int water = 0;

        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    // Approach 2: Explicit vertical column water = min(leftMax[i], rightMax[i]) - height[i]
    public int trapPrefixSuffix(int[] height) {
        int n = height.length;
        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int water = 0;
        for (int i = 0; i < n; i++) {
            water += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return water;
    }

    // Approach 3: Horizontal water pooling between left wall (stack.peek) and right wall (i)
    public int trapMonotonicStack(int[] height) {
        Deque<Integer> stack = new ArrayDeque<>();
        int water = 0;

        for (int i = 0; i < height.length; i++) {
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int bottomIdx = stack.pop();
                if (stack.isEmpty()) break;
                int leftIdx = stack.peek();
                int boundedHeight = Math.min(height[leftIdx], height[i]) - height[bottomIdx];
                int width = i - leftIdx - 1;
                water += boundedHeight * width;
            }
            stack.push(i);
        }
        return water;
    }

    public static void main(String[] args) {
        Window_P5_TrappingRainWater solver = new Window_P5_TrappingRainWater();
        int[] elevation1 = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int[] elevation2 = {4, 2, 0, 3, 2, 5};
        System.out.println("Test 1 Two Pointers:  " + solver.trapTwoPointers(elevation1));
        System.out.println("Test 1 Prefix/Suffix: " + solver.trapPrefixSuffix(elevation1));
        System.out.println("Test 1 Monotonic Stk: " + solver.trapMonotonicStack(elevation1));
        System.out.println("Test 2 Bowl:          " + solver.trap(elevation2));
    }
}
