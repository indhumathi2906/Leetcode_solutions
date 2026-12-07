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

    // 4. LeetCode 51: N-Queens
    public static int totalNQueens(int n) {
        return countQueens((1 << n) - 1, 0, 0, 0);
    }

    private static int countQueens(int allMask, int cols, int d1, int d2) {
        if (cols == allMask) return 1;
        int count = 0, avail = allMask & ~(cols | d1 | d2);
        while (avail != 0) {
            int bit = avail & -avail;
            avail -= bit;
            count += countQueens(allMask, cols | bit, (d1 | bit) << 1, (d2 | bit) >> 1);
        }
        return count;
    }

    // 5. LeetCode 79: Word Search
    public static boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (wordDfs(board, word, r, c, 0)) return true;
            }
        }
        return false;
    }

    private static boolean wordDfs(char[][] board, String word, int r, int c, int idx) {
        if (idx == word.length()) return true;
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length || board[r][c] != word.charAt(idx)) return false;
        char ch = board[r][c];
        board[r][c] = '#';
        boolean ok = wordDfs(board, word, r + 1, c, idx + 1) || wordDfs(board, word, r - 1, c, idx + 1)
                  || wordDfs(board, word, r, c + 1, idx + 1) || wordDfs(board, word, r, c - 1, idx + 1);
        board[r][c] = ch;
        return ok;
    }

    public static void main(String[] args) {
        System.out.println("P1 Subsets:         " + subsets(new int[]{1, 2, 3}).size());
        System.out.println("P2 Combination Sum: " + combinationSum(new int[]{2, 3, 6, 7}, 7));
        System.out.println("P3 Permutations:    " + permute(new int[]{1, 2, 3}).size());
        System.out.println("P4 N-Queens (8):    " + totalNQueens(8));
        char[][] grid = {{'A','B','C','E'},{'S','F','C','S'},{'A','D','E','E'}};
        System.out.println("P5 Word Search:     " + exist(grid, "ABCCED"));
    }
}
