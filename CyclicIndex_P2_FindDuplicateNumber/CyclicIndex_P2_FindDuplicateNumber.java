package CyclicIndex_P2_FindDuplicateNumber;

/**
 * LeetCode 287: Find the Duplicate Number
 * Given N + 1 integers each in [1..N], find the sole repeated value in O(1) extra space
 * without modifying the input array.
 */
public class CyclicIndex_P2_FindDuplicateNumber {

    /**
     * Approach 1: Floyd's Cycle Detection on Functional Graph i -> nums[i].
     * Duplicate target has in-degree >= 2, making it the cycle entry point from index 0.
     * Time Complexity: O(N), Space Complexity: O(1), Read-Only Input.
     */
    public int findDuplicate(int[] nums) {
        if (nums == null || nums.length < 2) return -1;
        int slow = nums[0];
        int fast = nums[0];

        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        // Distance from index 0 to cycle entry matches remaining steps from meeting node
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    /**
     * Approach 2: Pigeonhole Binary Search Over Value Range [1..N].
     * Counts elements <= mid; if count > mid, the duplicate must reside in [1..mid].
     * Time Complexity: O(N log N), Space Complexity: O(1), Read-Only Input.
     */
    public int findDuplicateBinarySearch(int[] nums) {
        int lo = 1;
        int hi = nums.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            int countLE = 0;
            for (int x : nums) {
                if (x <= mid) countLE++;
            }
            // By pigeonhole principle, > mid numbers in [1..mid] guarantees a duplicate <= mid
            if (countLE > mid) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * Approach 3: Bitwise Population Reconstruction Across Bits [0..30].
     * Sets bit b iff bit b appears more often in `nums` than in [1..N].
     * Time Complexity: O(N log N), Space Complexity: O(1).
     */
    public int findDuplicateBitwise(int[] nums) {
        int n = nums.length - 1;
        int duplicate = 0;
        for (int bit = 0; (1 << bit) <= n; bit++) {
            int mask = 1 << bit;
            int arrayBits = 0;
            int rangeBits = 0;
            for (int i = 0; i <= n; i++) {
                if ((nums[i] & mask) != 0) arrayBits++;
                if (i > 0 && (i & mask) != 0) rangeBits++;
            }
            if (arrayBits > rangeBits) {
                duplicate |= mask;
            }
        }
        return duplicate;
    }

    /**
     * Helper: Compute cycle length inside functional graph i -> nums[i] using slow/fast pointers.
     */
    public int cycleLength(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);

        int len = 0;
        do {
            slow = nums[slow];
            len++;
        } while (slow != fast);
        return len;
    }

    public static void main(String[] args) {
        CyclicIndex_P2_FindDuplicateNumber solver =
                new CyclicIndex_P2_FindDuplicateNumber();
        int[] nums = {3, 1, 3, 4, 2};
        System.out.println("Floyd Cycle Duplicate: " + solver.findDuplicate(nums));
        System.out.println("Pigeonhole BS Duplicate: "
                + solver.findDuplicateBinarySearch(nums));
        System.out.println("Bitwise Reconstructed: " + solver.findDuplicateBitwise(nums));
        System.out.println("Functional Graph Cycle Length: " + solver.cycleLength(nums));
    }
}
