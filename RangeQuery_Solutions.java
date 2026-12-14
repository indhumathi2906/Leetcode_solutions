import java.util.*;

/**
 * Combined Master Java File: Segment Tree & Fenwick Tree Range Queries Series
 * Covers LC 307 (Range Sum Query - Mutable), LC 315 (Count Smaller After Self),
 * LC 715 (Range Module), LC 493 (Reverse Pairs), and LC 699 (Falling Squares).
 */
public class RangeQuery_Solutions {

    // 1. LC 307: Range Sum Query - Mutable (Fenwick Tree)
    public static class NumArray {
        private final int[] nums;
        private final int[] bit;

        public NumArray(int[] nums) {
            this.nums = new int[nums.length];
            this.bit = new int[nums.length + 1];
            for (int i = 0; i < nums.length; i++) update(i, nums[i]);
        }

        public void update(int index, int val) {
            int delta = val - nums[index];
            nums[index] = val;
            for (int i = index + 1; i < bit.length; i += i & -i) bit[i] += delta;
        }

        private int prefix(int idx) {
            int sum = 0;
            for (int i = idx + 1; i > 0; i -= i & -i) sum += bit[i];
            return sum;
        }

        public int sumRange(int left, int right) {
            return prefix(right) - (left > 0 ? prefix(left - 1) : 0);
        }
    }

    // 2. LC 315: Count of Smaller Numbers After Self (Fenwick Tree)
    public static List<Integer> countSmaller(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int m = 0;
        for (int x : sorted) if (m == 0 || sorted[m - 1] != x) sorted[m++] = x;
        int[] uniq = Arrays.copyOf(sorted, m);
        int[] bit = new int[m + 1];
        Integer[] ans = new Integer[nums.length];
        for (int i = nums.length - 1; i >= 0; i--) {
            int rank = Arrays.binarySearch(uniq, nums[i]) + 1;
            int sum = 0;
            for (int idx = rank - 1; idx > 0; idx -= idx & -idx) sum += bit[idx];
            ans[i] = sum;
            for (int idx = rank; idx <= m; idx += idx & -idx) bit[idx]++;
        }
        return Arrays.asList(ans);
    }

    // 3. LC 715: Range Module (TreeMap Disjoint Intervals)
    public static class RangeModule {
        private final TreeMap<Integer, Integer> map = new TreeMap<>();

        public void addRange(int left, int right) {
            Integer start = map.floorKey(left);
            if (start != null && map.get(start) >= left) left = start;
            Map.Entry<Integer, Integer> cur = map.ceilingEntry(left);
            while (cur != null && cur.getKey() <= right) {
                right = Math.max(right, cur.getValue());
                map.remove(cur.getKey());
                cur = map.ceilingEntry(left);
            }
            map.put(left, right);
        }

        public boolean queryRange(int left, int right) {
            Map.Entry<Integer, Integer> e = map.floorEntry(left);
            return e != null && e.getValue() >= right;
        }

        public void removeRange(int left, int right) {
            Map.Entry<Integer, Integer> floor = map.floorEntry(left);
            if (floor != null && floor.getValue() > left) {
                int end = floor.getValue();
                map.put(floor.getKey(), left);
                if (end > right) {
                    map.put(right, end);
                    return;
                }
            }
            Map.Entry<Integer, Integer> cur = map.ceilingEntry(left);
            while (cur != null && cur.getKey() < right) {
                int end = cur.getValue();
                map.remove(cur.getKey());
                if (end > right) {
                    map.put(right, end);
                    break;
                }
                cur = map.ceilingEntry(left);
            }
        }
    }

    // 4. LC 493: Reverse Pairs (Merge Sort)
    public static int reversePairs(int[] nums) {
        return mergeCount(nums.clone(), new int[nums.length], 0, nums.length - 1);
    }

    private static int mergeCount(int[] a, int[] tmp, int l, int r) {
        if (l >= r) return 0;
        int mid = l + (r - l) / 2;
        int cnt = mergeCount(a, tmp, l, mid) + mergeCount(a, tmp, mid + 1, r);
        for (int i = l, j = mid + 1; i <= mid; i++) {
            while (j <= r && (long) a[i] > 2L * a[j]) j++;
            cnt += j - (mid + 1);
        }
        System.arraycopy(a, l, tmp, l, r - l + 1);
        int i = l, j = mid + 1, k = l;
        while (i <= mid && j <= r) a[k++] = tmp[i] <= tmp[j] ? tmp[i++] : tmp[j++];
        while (i <= mid) a[k++] = tmp[i++];
        while (j <= r) a[k++] = tmp[j++];
        return cnt;
    }

    // 5. LC 699: Falling Squares
    public static List<Integer> fallingSquares(int[][] positions) {
        int n = positions.length;
        int[] heights = new int[n];
        List<Integer> ans = new ArrayList<>(n);
        int best = 0;
        for (int i = 0; i < n; i++) {
            int l = positions[i][0], r = l + positions[i][1];
            int base = 0;
            for (int j = 0; j < i; j++) {
                int l2 = positions[j][0], r2 = l2 + positions[j][1];
                if (l < r2 && l2 < r) base = Math.max(base, heights[j]);
            }
            heights[i] = base + positions[i][1];
            best = Math.max(best, heights[i]);
            ans.add(best);
        }
        return ans;
    }

    public static void main(String[] args) {
        NumArray na = new NumArray(new int[]{1, 3, 5});
        System.out.println("Sum [0..2]: " + na.sumRange(0, 2));
        na.update(1, 2);
        System.out.println("Updated Sum [0..2]: " + na.sumRange(0, 2));
        System.out.println("Count Smaller: " + countSmaller(new int[]{5, 2, 6, 1}));
        System.out.println("Reverse Pairs: " + reversePairs(new int[]{2, 4, 3, 5, 1}));
        System.out.println("Falling Squares: " + fallingSquares(new int[][]{{1, 2}, {2, 3}, {6, 1}}));
    }
}
