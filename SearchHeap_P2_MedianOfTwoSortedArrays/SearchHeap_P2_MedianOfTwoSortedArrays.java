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

    public double findMedianBinaryPartition(int[] nums1, int[] nums2) {
        return 0.0;
    }
}
