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
            // Linear O(N) Fenwick construction propagates each slot to its immediate ancestor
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
                // Odd left index is a right child, so include it and advance right
                if ((left & 1) == 1) sum += tree[left++];
                if ((right & 1) == 1) sum += tree[--right];
            }
            return sum;
        }
    }

    /**
     * Approach 3: Square-Root Block Decomposition (O(sqrt(N)) query, O(1) update).
     */
    public static class SqrtDecomposition {
        private final int[] nums;
        private final int[] blocks;
        private final int blockSize;

        public SqrtDecomposition(int[] nums) {
            this.nums = nums.clone();
            this.blockSize = Math.max(1, (int) Math.sqrt(nums.length));
            int numBlocks = (nums.length + blockSize - 1) / blockSize;
            this.blocks = new int[numBlocks];
            for (int i = 0; i < nums.length; i++) {
                blocks[i / blockSize] += nums[i];
            }
        }

        public void update(int index, int val) {
            blocks[index / blockSize] += val - nums[index];
            nums[index] = val;
        }

        public int sumRange(int left, int right) {
            int sum = 0;
            int startBlock = left / blockSize;
            int endBlock = right / blockSize;
            if (startBlock == endBlock) {
                for (int i = left; i <= right; i++) sum += nums[i];
            } else {
                int firstEnd = (startBlock + 1) * blockSize;
                for (int i = left; i < firstEnd; i++) sum += nums[i];
                for (int b = startBlock + 1; b < endBlock; b++) sum += blocks[b];
                for (int i = endBlock * blockSize; i <= right; i++) sum += nums[i];
            }
            return sum;
        }
    }

    /**
     * Helper: Find smallest index i whose prefix sum >= target (assuming non-negative entries).
     */
    public int lowerBoundPrefix(int target) {
        int pos = 0;
        int acc = 0;
        int maxBit = Integer.highestOneBit(Math.max(1, n));
        for (int step = maxBit; step > 0; step >>= 1) {
            int next = pos + step;
            if (next <= n && acc + bit[next] < target) {
                acc += bit[next];
                pos = next;
            }
        }
        return pos;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        RangeQuery_P1_RangeSumQueryMutable bit = new RangeQuery_P1_RangeSumQueryMutable(arr);
        IterativeSegmentTree seg = new IterativeSegmentTree(arr);
        SqrtDecomposition sqrt = new SqrtDecomposition(arr);
        System.out.println("Initial sum [1..4] (BIT): " + bit.sumRange(1, 4));
        bit.update(2, 10);
        seg.update(2, 10);
        sqrt.update(2, 10);
        System.out.println("Updated sum [1..4] (BIT/Seg/Sqrt): "
                + bit.sumRange(1, 4) + " / " + seg.sumRange(1, 4) + " / " + sqrt.sumRange(1, 4));
        System.out.println("Prefix >= 15 index: " + bit.lowerBoundPrefix(15));
    }
}
