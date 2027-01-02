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

    public List<List<String>> partition(String s) {
        if (s == null || s.isEmpty()) return new ArrayList<>();
        return new ArrayList<>();
    }
}
