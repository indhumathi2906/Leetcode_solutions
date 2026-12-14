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

    /**
     * Approach 2: Bottom-Up Iterative Segment Tree (2N array).
     */
    public static class IterativeSegmentTree {
        private final int n;
        private final int[] tree;

        public IterativeSegmentTree(int[] nums) {
            this.n = nums.length;
            this.tree = new int[2 * n];
            System.arraycopy(nums, 0, tree, n, n);
            for (int i = n - 1; i > 0; i--) {
                tree[i] = tree[i << 1] + tree[(i << 1) | 1];
            }
        }

        public void update(int pos, int val) {
            pos += n;
            tree[pos] = val;
            while (pos > 1) {
                pos >>= 1;
                tree[pos] = tree[pos << 1] + tree[(pos << 1) | 1];
            }
        }

        public int sumRange(int left, int right) {
            int sum = 0;
            for (left += n, right += n + 1; left < right; left >>= 1, right >>= 1) {
                if ((left & 1) == 1) sum += tree[left++];
                if ((right & 1) == 1) sum += tree[--right];
            }
            return sum;
        }
    }
}
