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

    // 4. LC 448: Find All Numbers Disappeared in an Array
    public static List<Integer> findDisappearedNumbers(int[] nums) {
        int[] a = nums.clone();
        for (int i = 0; i < a.length; i++) {
            int idx = Math.abs(a[i]) - 1;
            if (a[idx] > 0) a[idx] = -a[idx];
        }
        List<Integer> missing = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) missing.add(i + 1);
        }
        return missing;
    }

    // 5. LC 765: Couples Holding Hands
    public static int minSwapsCouples(int[] row) {
        int[] arr = row.clone();
        int n = arr.length;
        int[] pos = new int[n];
        for (int i = 0; i < n; i++) pos[arr[i]] = i;
        int swaps = 0;
        for (int i = 0; i < n; i += 2) {
            int partner = arr[i] ^ 1;
            if (arr[i + 1] != partner) {
                swaps++;
                int pIdx = pos[partner];
                int other = arr[i + 1];
                arr[pIdx] = other;
                arr[i + 1] = partner;
                pos[other] = pIdx;
                pos[partner] = i + 1;
            }
        }
        return swaps;
    }

    public static void main(String[] args) {
        System.out.println("First Missing Positive: " + firstMissingPositive(new int[]{3, 4, -1, 1}));
        System.out.println("Duplicate Number: " + findDuplicate(new int[]{3, 1, 3, 4, 2}));
        System.out.println("All Duplicates: " + findDuplicates(new int[]{4, 3, 2, 7, 8, 2, 3, 1}));
        System.out.println("Disappeared: " + findDisappearedNumbers(new int[]{4, 3, 2, 7, 8, 2, 3, 1}));
        System.out.println("Couple Swaps: " + minSwapsCouples(new int[]{0, 2, 1, 3}));
    }
}
