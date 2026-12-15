package StringMatch_P1_FindFirstOccurrence;

import java.util.*;

/**
 * LeetCode 28: Find the Index of the First Occurrence in a String (strStr)
 * Return the first starting index of needle in haystack, or -1 if absent.
 */
public class StringMatch_P1_FindFirstOccurrence {

    public int strStr(String haystack, String needle) {
        if (needle == null || needle.isEmpty()) return 0;
        if (haystack == null || haystack.length() < needle.length()) return -1;
        return -1;
    }
}
