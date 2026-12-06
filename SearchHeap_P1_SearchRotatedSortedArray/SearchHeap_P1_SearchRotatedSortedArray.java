package SearchHeap_P1_SearchRotatedSortedArray;

/**
 * LeetCode 33: Search in Rotated Sorted Array
 *
 * Given an integer array nums sorted in ascending order and rotated at an unknown pivot,
 * return the index of target in O(log n) runtime, or -1 if not present.
 *
 * Time Complexity: O(log N)
 * Space Complexity: O(1)
 */
public class SearchHeap_P1_SearchRotatedSortedArray {

    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        return searchOnePass(nums, target);
    }

    // Approach 1: At least one half around mid is strictly sorted; check if target lies within it
    public int searchOnePass(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;

            if (nums[left] <= nums[mid]) {
                // Left half [left..mid] is sorted
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else {
                // Right half [mid..right] is sorted
                if (target > nums[mid] && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    // Approach 2: Locate minimum element pivot first, then run standard binary search on one segment
    public int searchWithPivot(int[] nums, int target) {
        int n = nums.length;
        int pivot = findMinIndex(nums);

        if (target >= nums[pivot] && target <= nums[n - 1]) {
            return binarySearch(nums, pivot, n - 1, target);
        }
        return binarySearch(nums, 0, pivot - 1, target);
    }

    public int findMinIndex(int[] nums) {
        int left = 0, right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private int binarySearch(int[] nums, int left, int right, int target) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            if (nums[mid] < target) left = mid + 1;
            else right = mid - 1;
        }
        return -1;
    }

    public boolean searchWithDuplicates(int[] nums, int target) {
        int left = 0, right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return true;
            if (nums[left] == nums[mid] && nums[mid] == nums[right]) {
                left++;
                right--;
            } else if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[right]) left = mid + 1;
                else right = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SearchHeap_P1_SearchRotatedSortedArray solver = new SearchHeap_P1_SearchRotatedSortedArray();
        int[] rotated = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("Test 1 One-Pass (0):   " + solver.searchOnePass(rotated, 0));
        System.out.println("Test 2 Pivot-Find (3): " + solver.searchWithPivot(rotated, 3));
        System.out.println("Test 3 Min Index:      " + solver.findMinIndex(rotated));
        System.out.println("Test 4 Duplicates (0): " + solver.searchWithDuplicates(new int[]{2, 5, 6, 0, 0, 1, 2}, 0));
    }
}
