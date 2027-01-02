package Palindrome_P3_PalindromePartitioning;

import java.util.*;

/**
 * LeetCode 131: Palindrome Partitioning
 * Partition string s so every substring in the partition is a palindrome;
 * return all possible palindrome partitionings.
 */
public class Palindrome_P3_PalindromePartitioning {

    private boolean[][] buildPalindromeTable(String s) {
        int n = s.length();
        boolean[][] isPal = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                isPal[i][j] = s.charAt(i) == s.charAt(j)
                        && (j - i <= 2 || isPal[i + 1][j - 1]);
            }
        }
        return isPal;
    }

    /**
     * Approach 1: DP Palindrome Precomputation + O(1) Cut Validation Backtracking.
     * Time Complexity: O(N * 2^N), Space Complexity: O(N^2) for DP table + path.
     */
    public List<List<String>> partition(String s) {
        List<List<String>> results = new ArrayList<>();
        if (s == null || s.isEmpty()) return results;
        boolean[][] isPal = buildPalindromeTable(s);
        backtrack(s, 0, isPal, new ArrayList<>(), results);
        return results;
    }

    private void backtrack(
            String s,
            int start,
            boolean[][] isPal,
            List<String> current,
            List<List<String>> results) {
        if (start == s.length()) {
            results.add(new ArrayList<>(current));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            // Precomputed O(1) lookup avoids re-scanning substrings inside deep backtracking branches
            if (isPal[start][end]) {
                current.add(s.substring(start, end + 1));
                backtrack(s, end + 1, isPal, current, results);
                current.remove(current.size() - 1);
            }
        }
    }

    /**
     * Approach 2: On-the-Fly Two-Pointer Backtracking (O(N) Auxiliary Space Without N^2 Table).
     */
    public List<List<String>> partitionLowSpace(String s) {
        List<List<String>> res = new ArrayList<>();
        if (s == null || s.isEmpty()) return res;
        dfsTwoPointer(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void dfsTwoPointer(
            String s, int start, List<String> path, List<List<String>> res) {
        if (start == s.length()) {
            res.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (isPalindromeRange(s, start, end)) {
                path.add(s.substring(start, end + 1));
                dfsTwoPointer(s, end + 1, path, res);
                path.remove(path.size() - 1);
            }
        }
    }

    private boolean isPalindromeRange(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l++) != s.charAt(r--)) return false;
        }
        return true;
    }

    /**
     * Approach 3: Minimum Cuts Needed for Palindrome Partitioning (LeetCode 132) in O(N^2).
     */
    public int minCut(String s) {
        if (s == null || s.length() <= 1) return 0;
        int n = s.length();
        boolean[][] isPal = buildPalindromeTable(s);
        int[] cuts = new int[n];

        for (int i = 0; i < n; i++) {
            // Whole prefix [0..i] is already a palindrome -> requires 0 cuts
            if (isPal[0][i]) {
                cuts[i] = 0;
            } else {
                int minCuts = i;
                for (int j = 1; j <= i; j++) {
                    if (isPal[j][i]) {
                        minCuts = Math.min(minCuts, cuts[j - 1] + 1);
                    }
                }
                cuts[i] = minCuts;
            }
        }
        return cuts[n - 1];
    }

    /**
     * Helper: Count total distinct valid palindrome partitionings without constructing lists.
     */
    public int countAllPartitions(String s) {
        if (s == null || s.isEmpty()) return 0;
        int n = s.length();
        boolean[][] isPal = buildPalindromeTable(s);
        int[] ways = new int[n + 1];
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPal[j][i - 1]) {
                    ways[i] += ways[j];
                }
            }
        }
        return ways[n];
    }

    public static void main(String[] args) {
        Palindrome_P3_PalindromePartitioning solver =
                new Palindrome_P3_PalindromePartitioning();
        String s = "aab";
        System.out.println("DP + Backtrack ('aab'): " + solver.partition(s));
        System.out.println("Low-Space ('aab'): " + solver.partitionLowSpace(s));
        System.out.println("Min Cuts ('aab'): " + solver.minCut(s));
        System.out.println("Total Partition Ways ('aab'): " + solver.countAllPartitions(s));
    }
}
