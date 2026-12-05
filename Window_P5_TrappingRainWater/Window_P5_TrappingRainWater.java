package Window_P5_TrappingRainWater;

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

    public int trapTwoPointers(int[] height) {
        return 0;
    }
}
