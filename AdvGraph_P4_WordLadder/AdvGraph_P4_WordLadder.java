package AdvGraph_P4_WordLadder;

import java.util.*;

/**
 * LeetCode 127: Word Ladder
 * Find the number of words in the shortest transformation sequence from beginWord to endWord,
 * changing one letter at a time through words in wordList.
 */
public class AdvGraph_P4_WordLadder {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) return 0;
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        if (beginWord.equals(endWord)) return 1;
        return 0;
    }
}
