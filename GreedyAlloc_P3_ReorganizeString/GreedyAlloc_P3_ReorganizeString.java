package GreedyAlloc_P3_ReorganizeString;

import java.util.*;

/**
 * LeetCode 767: Reorganize String
 * Rearrange characters of s so no two adjacent characters are identical,
 * or return "" if impossible.
 */
public class GreedyAlloc_P3_ReorganizeString {

    public String reorganizeString(String s) {
        if (s == null || s.isEmpty()) return "";
        if (s.length() == 1) return s;
        return "";
    }
}
