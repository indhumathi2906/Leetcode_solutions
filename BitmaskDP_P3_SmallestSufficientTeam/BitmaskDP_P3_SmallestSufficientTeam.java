package BitmaskDP_P3_SmallestSufficientTeam;

import java.util.*;

/**
 * LeetCode 1125: Smallest Sufficient Team
 * Given required skills and each candidate's skill list, return the indices of
 * a minimum-size team covering all required skills.
 */
public class BitmaskDP_P3_SmallestSufficientTeam {

    private int[] encodePeopleMasks(String[] reqSkills, List<List<String>> people) {
        Map<String, Integer> skillId = new HashMap<>();
        for (int i = 0; i < reqSkills.length; i++) {
            skillId.put(reqSkills[i], i);
        }
        int[] masks = new int[people.size()];
        for (int p = 0; p < people.size(); p++) {
            int mask = 0;
            for (String s : people.get(p)) {
                Integer bit = skillId.get(s);
                if (bit != null) {
                    mask |= (1 << bit);
                }
            }
            masks[p] = mask;
        }
        return masks;
    }

    /**
     * Approach 1: Bottom-Up Skill Bitmask DP Packing Team Members into 64-Bit Longs.
     * Supports up to 60 people cleanly without per-state List allocations.
     * Time Complexity: O(P * 2^S), Space Complexity: O(2^S).
     */
    public int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        if (reqSkills == null || reqSkills.length == 0) return new int[0];
        int s = reqSkills.length;
        int fullSkills = (1 << s) - 1;
        int[] personMasks = encodePeopleMasks(reqSkills, people);

        long[] teamDp = new long[1 << s];
        int[] teamSize = new int[1 << s];
        Arrays.fill(teamSize, Integer.MAX_VALUE / 2);
        teamSize[0] = 0;

        for (int p = 0; p < personMasks.length; p++) {
            int pMask = personMasks[p];
            if (pMask == 0) continue;
            for (int cur = fullSkills; cur >= 0; cur--) {
                if (teamSize[cur] >= Integer.MAX_VALUE / 4) continue;
                int next = cur | pMask;
                if (next == cur) continue;
                if (teamSize[cur] + 1 < teamSize[next]) {
                    teamSize[next] = teamSize[cur] + 1;
                    teamDp[next] = teamDp[cur] | (1L << p);
                }
            }
        }

        long bestTeamBits = teamDp[fullSkills];
        int[] result = new int[Long.bitCount(bestTeamBits)];
        int write = 0;
        for (int p = 0; p < people.size(); p++) {
            if ((bestTeamBits & (1L << p)) != 0L) {
                result[write++] = p;
            }
        }
        return result;
    }
}
