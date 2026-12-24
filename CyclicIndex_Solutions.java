import java.util.*;

/**
 * Combined Master Java File: Cyclic Sort, Pigeonhole & In-Place Array Indexing Series
 * Covers LC 41 (First Missing Positive), LC 287 (Find Duplicate Number),
 * LC 442 (Find All Duplicates), LC 448 (Find Disappeared Numbers),
 * and LC 765 (Couples Holding Hands).
 */
public class CyclicIndex_Solutions {

    // 1. LC 41: First Missing Positive
    public static int firstMissingPositive(int[] nums) {
        int[] a = nums.clone();
        int n = a.length;
        for (int i = 0; i < n; i++) {
            while (a[i] >= 1 && a[i] <= n && a[a[i] - 1] != a[i]) {
                int tmp = a[a[i] - 1];
                a[a[i] - 1] = a[i];
                a[i] = tmp;
            }
        }
        for (int i = 0; i < n; i++) {
            if (a[i] != i + 1) return i + 1;
        }
        return n + 1;
    }

    // 2. LC 287: Find the Duplicate Number (Floyd's Cycle Detection)
    public static int findDuplicate(int[] nums) {
        int slow = nums[0], fast = nums[0];
        do {
            slow = nums[slow];
            fast = nums[nums[fast]];
        } while (slow != fast);
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }
        return slow;
    }

    // 3. LC 442: Find All Duplicates in an Array
    public static List<Integer> findDuplicates(int[] nums) {
        int[] a = nums.clone();
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            int val = Math.abs(a[i]);
            if (a[val - 1] < 0) out.add(val);
            else a[val - 1] = -a[val - 1];
        }
        return out;
    }
}
