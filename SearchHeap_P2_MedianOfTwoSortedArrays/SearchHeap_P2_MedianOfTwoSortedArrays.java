package SearchHeap_P2_MedianOfTwoSortedArrays;

/**
 * LeetCode 4: Median of Two Sorted Arrays
 *
 * Given two sorted arrays nums1 and nums2 of size m and n respectively,
 * return the median of the two sorted arrays in O(log(m + n)) time.
 *
 * Time Complexity: O(log(min(M, N)))
 * Space Complexity: O(1)
 */
public class SearchHeap_P2_MedianOfTwoSortedArrays {

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if ((nums1 == null || nums1.length == 0) && (nums2 == null || nums2.length == 0)) {
            return 0.0;
        }
        return findMedianBinaryPartition(nums1, nums2);
    }

    // Approach 1: Binary search cut index i on smaller array so left half has (m+n+1)/2 items
    public double findMedianBinaryPartition(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianBinaryPartition(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;
        int left = 0;
        int right = m;

        while (left <= right) {
            int i = left + (right - left) / 2;
            int j = (m + n + 1) / 2 - i;

            int leftA = (i == 0) ? Integer.MIN_VALUE : nums1[i - 1];
            int rightA = (i == m) ? Integer.MAX_VALUE : nums1[i];
            int leftB = (j == 0) ? Integer.MIN_VALUE : nums2[j - 1];
            int rightB = (j == n) ? Integer.MAX_VALUE : nums2[j];

            // Valid partition holds iff max(left) <= min(right) across both arrays
            if (leftA <= rightB && leftB <= rightA) {
                if ((m + n) % 2 == 0) {
                    return (Math.max(leftA, leftB) + Math.min(rightA, rightB)) / 2.0;
                }
                return Math.max(leftA, leftB);
            } else if (leftA > rightB) {
                right = i - 1;
            } else {
                left = i + 1;
            }
        }
        return 0.0;
    }

    // Approach 2: Linear two-pointer walk tracking only last two elements for O(1) space
    public double findMedianTwoPointer(int[] nums1, int[] nums2) {
        int m = nums1.length, n = nums2.length;
        int total = m + n;
        int p1 = 0, p2 = 0;
        int prev = 0, curr = 0;

        for (int step = 0; step <= total / 2; step++) {
            prev = curr;
            if (p1 < m && (p2 >= n || nums1[p1] <= nums2[p2])) {
                curr = nums1[p1++];
            } else {
                curr = nums2[p2++];
            }
        }
        return total % 2 == 0 ? (prev + curr) / 2.0 : curr;
    }

    public int findKthSmallest(int[] a, int startA, int[] b, int startB, int k) {
        if (startA >= a.length) return b[startB + k - 1];
        if (startB >= b.length) return a[startA + k - 1];
        if (k == 1) return Math.min(a[startA], b[startB]);

        int midA = (startA + k / 2 - 1 < a.length) ? a[startA + k / 2 - 1] : Integer.MAX_VALUE;
        int midB = (startB + k / 2 - 1 < b.length) ? b[startB + k / 2 - 1] : Integer.MAX_VALUE;

        if (midA < midB) {
            return findKthSmallest(a, startA + k / 2, b, startB, k - k / 2);
        }
        return findKthSmallest(a, startA, b, startB + k / 2, k - k / 2);
    }

    public static void main(String[] args) {
        SearchHeap_P2_MedianOfTwoSortedArrays solver = new SearchHeap_P2_MedianOfTwoSortedArrays();
        System.out.println("Test 1 Binary Odd:  " + solver.findMedianBinaryPartition(new int[]{1, 3}, new int[]{2}));
        System.out.println("Test 2 Binary Even: " + solver.findMedianBinaryPartition(new int[]{1, 2}, new int[]{3, 4}));
        System.out.println("Test 3 TwoPointer:  " + solver.findMedianTwoPointer(new int[]{1, 2}, new int[]{3, 4}));
        System.out.println("Test 4 Kth(3):      " + solver.findKthSmallest(new int[]{1, 3}, 0, new int[]{2, 4}, 0, 3));
    }
}
