package SubarrayHash_P1_ContinuousSubarraySum;

import java.util.*;

/**
 * LeetCode 523: Continuous Subarray Sum
 * Return true if nums has a good subarray of length >= 2 whose sum is a multiple of k.
 */
public class SubarrayHash_P1_ContinuousSubarraySum {

    /**
     * Approach 1: Prefix Sum Remainder HashMap Storing Earliest Index.
     * Seeds remainder 0 at index -1 so subarrays starting at 0 satisfy (i - (-1)) >= 2.
     * Time Complexity: O(N), Space Complexity: O(min(N, k)).
     */
    public boolean checkSubarraySum(int[] nums, int k) {
        if (nums == null || nums.length < 2) return false;
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);

        int runningMod = 0;
        for (int i = 0; i < nums.length; i++) {
            runningMod = (runningMod + nums[i]) % k;
            Integer prevIdx = firstSeen.get(runningMod);
            if (prevIdx != null) {
                if (i - prevIdx >= 2) {
                    return true;
                }
            } else {
                // Only insert on first encounter so future matches maximize (i - prevIdx) length
                firstSeen.put(runningMod, i);
            }
        }
        return false;
    }

    /**
     * Approach 2: Generalized Signed-Safe Remainder HashMap (Handles Negative Elements & Zero k).
     */
    public boolean checkSubarraySumGeneralized(int[] nums, int k) {
        if (nums == null || nums.length < 2) return false;
        Map<Integer, Integer> earliest = new HashMap<>();
        earliest.put(0, -1);
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            int key = (k == 0) ? sum : ((sum % k) + Math.abs(k)) % Math.abs(k);
            Integer prev = earliest.get(key);
            if (prev != null) {
                if (i - prev >= 2) return true;
            } else {
                earliest.put(key, i);
            }
        }
        return false;
    }

    /**
     * Approach 3: HashSet Delayed-Insertion Strategy (Enforces Length >= 2 Automatically).
     * Delays inserting `prevMod` by one step so adjacent single-element matches are skipped.
     */
    public boolean checkSubarraySumDelayedSet(int[] nums, int k) {
        if (nums == null || nums.length < 2) return false;
        Set<Integer> seenTwoStepsBack = new HashSet<>();
        int prevMod = 0;
        int curSum = 0;

        for (int num : nums) {
            curSum += num;
            int curMod = (k == 0) ? curSum : curSum % k;
            if (seenTwoStepsBack.contains(curMod)) {
                return true;
            }
            // Adding prevMod after checking curMod automatically ensures distance >= 2
            seenTwoStepsBack.add(prevMod);
            prevMod = curMod;
        }
        return false;
    }

    /**
     * Helper: Return the earliest [start, end] index bounds of a valid subarray, or empty array.
     */
    public int[] findGoodSubarrayBounds(int[] nums, int k) {
        if (nums == null || nums.length < 2) return new int[0];
        Map<Integer, Integer> firstIdx = new HashMap<>();
        firstIdx.put(0, -1);
        int mod = 0;
        for (int i = 0; i < nums.length; i++) {
            mod = (mod + nums[i]) % k;
            Integer prev = firstIdx.get(mod);
            if (prev != null && i - prev >= 2) {
                return new int[]{prev + 1, i};
            }
            firstIdx.putIfAbsent(mod, i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        SubarrayHash_P1_ContinuousSubarraySum solver =
                new SubarrayHash_P1_ContinuousSubarraySum();
        int[] nums = {23, 2, 4, 6, 7};
        System.out.println("HashMap (k=6): " + solver.checkSubarraySum(nums, 6));
        System.out.println("Delayed Set (k=6): " + solver.checkSubarraySumDelayedSet(nums, 6));
        System.out.println("Generalized Neg ([-1,-5], k=6): "
                + solver.checkSubarraySumGeneralized(new int[]{-1, -5}, 6));
        System.out.println("Good Subarray Bounds: "
                + Arrays.toString(solver.findGoodSubarrayBounds(nums, 6)));
    }
}
