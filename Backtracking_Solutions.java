import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Combined Master File: Backtracking & Recursion Series (5 Classic Problems)
 * Covers LC 78, LC 39, LC 46, LC 51, and LC 79.
 */
public class Backtracking_Solutions {

    // 1. LeetCode 78: Subsets
    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        buildSubsets(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void buildSubsets(int[] nums, int start, List<Integer> cur, List<List<Integer>> res) {
        res.add(new ArrayList<>(cur));
        for (int i = start; i < nums.length; i++) {
            cur.add(nums[i]);
            buildSubsets(nums, i + 1, cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    // 2. LeetCode 39: Combination Sum
    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        buildCombos(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private static void buildCombos(int[] nums, int start, int rem, List<Integer> cur, List<List<Integer>> res) {
        if (rem == 0) { res.add(new ArrayList<>(cur)); return; }
        for (int i = start; i < nums.length && nums[i] <= rem; i++) {
            cur.add(nums[i]);
            buildCombos(nums, i, rem - nums[i], cur, res);
            cur.remove(cur.size() - 1);
        }
    }

    // 3. LeetCode 46: Permutations
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        buildPerms(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    private static void buildPerms(int[] nums, boolean[] used, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == nums.length) { res.add(new ArrayList<>(cur)); return; }
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;
            used[i] = true; cur.add(nums[i]);
            buildPerms(nums, used, cur, res);
            cur.remove(cur.size() - 1); used[i] = false;
        }
    }
}
