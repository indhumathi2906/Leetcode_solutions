package RangeQuery_P1_RangeSumQueryMutable;

/**
 * LeetCode 307: Range Sum Query - Mutable
 * Support O(log N) point updates and range sum queries on an integer array.
 */
public class RangeQuery_P1_RangeSumQueryMutable {

    private final int n;
    private final int[] nums;
    private final int[] bit;

    /**
     * Approach 1: Binary Indexed Tree (Fenwick Tree) with O(N) Build.
     * update & sumRange run in O(log N) time and O(N) total space.
     */
    public RangeQuery_P1_RangeSumQueryMutable(int[] nums) {
        this.n = nums.length;
        this.nums = new int[n];
        this.bit = new int[n + 1];
        for (int i = 0; i < n; i++) {
            this.nums[i] = nums[i];
            this.bit[i + 1] += nums[i];
            int parent = i + 1 + ((i + 1) & -(i + 1));
            if (parent <= n) {
                this.bit[parent] += this.bit[i + 1];
            }
        }
    }

    private void addDelta(int index, int delta) {
        for (int i = index + 1; i <= n; i += i & -i) {
            bit[i] += delta;
        }
    }

    private int prefixSum(int index) {
        int sum = 0;
        for (int i = index + 1; i > 0; i -= i & -i) {
            sum += bit[i];
        }
        return sum;
    }

    public void update(int index, int val) {
        int delta = val - nums[index];
        nums[index] = val;
        addDelta(index, delta);
    }

    public int sumRange(int left, int right) {
        return prefixSum(right) - (left > 0 ? prefixSum(left - 1) : 0);
    }
}
