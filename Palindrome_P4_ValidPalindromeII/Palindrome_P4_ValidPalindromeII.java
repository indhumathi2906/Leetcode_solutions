package Palindrome_P4_ValidPalindromeII;

/**
 * LeetCode 680: Valid Palindrome II
 * Determine whether string s can become a palindrome after deleting at most one character.
 */
public class Palindrome_P4_ValidPalindromeII {

    private boolean isStrictPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left++) != s.charAt(right--)) {
                return false;
            }
        }
        return true;
    }

    public boolean validPalindrome(String s) {
        if (s == null || s.length() <= 2) return true;
        return isStrictPalindrome(s, 0, s.length() - 1);
    }
}
