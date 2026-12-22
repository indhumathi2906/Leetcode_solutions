package AdvGraph_P4_WordLadder;

import java.util.*;

/**
 * LeetCode 127: Word Ladder
 * Find the number of words in the shortest transformation sequence from beginWord to endWord,
 * changing one letter at a time through words in wordList.
 */
public class AdvGraph_P4_WordLadder {

    /**
     * Approach 1: Bidirectional BFS (Always Expands Smaller Frontier).
     * Dramatically shrinks search states from b^d to 2 * b^(d/2).
     * Time Complexity: O(N * L^2), Space Complexity: O(N * L).
     */
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if (beginWord == null || endWord == null || wordList == null) return 0;
        Set<String> dict = new HashSet<>(wordList);
        if (!dict.contains(endWord)) return 0;
        if (beginWord.equals(endWord)) return 1;

        Set<String> beginSet = new HashSet<>();
        Set<String> endSet = new HashSet<>();
        beginSet.add(beginWord);
        endSet.add(endWord);
        dict.remove(beginWord);
        dict.remove(endWord);

        int length = 2;
        while (!beginSet.isEmpty() && !endSet.isEmpty()) {
            if (beginSet.size() > endSet.size()) {
                Set<String> swap = beginSet;
                beginSet = endSet;
                endSet = swap;
            }

            Set<String> nextFrontier = new HashSet<>();
            for (String word : beginSet) {
                char[] chars = word.toCharArray();
                for (int i = 0; i < chars.length; i++) {
                    char orig = chars[i];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == orig) continue;
                        chars[i] = c;
                        String cand = new String(chars);
                        if (endSet.contains(cand)) {
                            return length;
                        }
                        if (dict.remove(cand)) {
                            nextFrontier.add(cand);
                        }
                    }
                    chars[i] = orig;
                }
            }
            beginSet = nextFrontier;
            length++;
        }
        return 0;
    }
}
