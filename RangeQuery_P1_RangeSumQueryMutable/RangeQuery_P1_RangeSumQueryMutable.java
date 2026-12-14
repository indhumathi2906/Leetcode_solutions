package RangeQuery_P1_RangeSumQueryMutable;

/**
 * LeetCode 307: Range Sum Query - Mutable
 * Support O(log N) point updates and range sum queries on an integer array.
 */
public class RangeQuery_P1_RangeSumQueryMutable {

    private final int n;
    private final int[] nums;
    private final int[] bit;

    public RangeQuery_P1_RangeSumQueryMutable(int[] nums) {
        this.n = nums.length;
        this.nums = new int[n];
        this.bit = new int[n + 1];
    }

    public void update(int index, int val) {
    }

    public int sumRange(int left, int right) {
        return 0;
    }
}
