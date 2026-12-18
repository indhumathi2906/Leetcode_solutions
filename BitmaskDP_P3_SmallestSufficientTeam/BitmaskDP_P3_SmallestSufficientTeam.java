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

    public int[] smallestSufficientTeam(String[] reqSkills, List<List<String>> people) {
        if (reqSkills == null || reqSkills.length == 0) return new int[0];
        return new int[0];
    }
}
