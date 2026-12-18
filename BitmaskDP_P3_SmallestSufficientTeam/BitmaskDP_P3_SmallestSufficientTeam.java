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
                    // Store chosen person indices as a 64-bit team bitset for O(1) transitions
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

    /**
     * Approach 2: Top-Down Skill-Mask Memoized Search Picking Rarest Uncovered Skill First.
     * Prunes dominated candidates whose skill mask is a subset of another person's skills.
     */
    public int[] smallestSufficientTeamPrunedDFS(
            String[] reqSkills, List<List<String>> people) {
        if (reqSkills == null || reqSkills.length == 0) return new int[0];
        int s = reqSkills.length;
        int pCount = people.size();
        int[] masks = encodePeopleMasks(reqSkills, people);

        boolean[] dominated = new boolean[pCount];
        for (int i = 0; i < pCount; i++) {
            if (masks[i] == 0) {
                dominated[i] = true;
                continue;
            }
            for (int j = 0; j < pCount; j++) {
                // Any candidate whose skills are wholly covered by candidate j can be ignored
                if (i != j && !dominated[j] && (masks[i] & masks[j]) == masks[i]) {
                    if (masks[i] < masks[j] || i > j) {
                        dominated[i] = true;
                        break;
                    }
                }
            }
        }

        long[] bestMask = {~0L};
        int[] bestSize = {pCount + 1};
        searchRareSkill(0, (1 << s) - 1, s, masks, dominated, 0L, 0, bestMask, bestSize);

        int[] ans = new int[bestSize[0]];
        int k = 0;
        for (int i = 0; i < pCount; i++) {
            if ((bestMask[0] & (1L << i)) != 0L) ans[k++] = i;
        }
        return ans;
    }

    private void searchRareSkill(
            int curMask,
            int fullMask,
            int numSkills,
            int[] pMasks,
            boolean[] dominated,
            long chosenTeam,
            int chosenSize,
            long[] bestMask,
            int[] bestSize) {
        if (chosenSize >= bestSize[0]) return;
        if (curMask == fullMask) {
            bestSize[0] = chosenSize;
            bestMask[0] = chosenTeam;
            return;
        }
        int missingSkill = Integer.numberOfTrailingZeros(~curMask & fullMask);
        for (int p = 0; p < pMasks.length; p++) {
            if (!dominated[p] && (pMasks[p] & (1 << missingSkill)) != 0) {
                searchRareSkill(
                        curMask | pMasks[p],
                        fullMask,
                        numSkills,
                        pMasks,
                        dominated,
                        chosenTeam | (1L << p),
                        chosenSize + 1,
                        bestMask,
                        bestSize);
            }
        }
    }

    /**
     * Approach 3: Greedy Set-Cover Approximation Baseline (Useful Upper Bound).
     */
    public int[] greedySetCoverApprox(String[] reqSkills, List<List<String>> people) {
        int full = (1 << reqSkills.length) - 1;
        int[] masks = encodePeopleMasks(reqSkills, people);
        int covered = 0;
        List<Integer> picked = new ArrayList<>();

        while (covered != full) {
            int bestP = -1;
            int bestGain = 0;
            for (int p = 0; p < masks.length; p++) {
                int gain = Integer.bitCount(masks[p] & ~covered);
                if (gain > bestGain) {
                    bestGain = gain;
                    bestP = p;
                }
            }
            if (bestP == -1) break;
            covered |= masks[bestP];
            picked.add(bestP);
        }
        return picked.stream().mapToInt(Integer::intValue).toArray();
    }

    /**
     * Helper: Verify that a chosen index array covers every required skill bit.
     */
    public boolean verifiesCoverage(String[] reqSkills, List<List<String>> people, int[] team) {
        int[] masks = encodePeopleMasks(reqSkills, people);
        int covered = 0;
        for (int p : team) covered |= masks[p];
        return covered == (1 << reqSkills.length) - 1;
    }

    public static void main(String[] args) {
        BitmaskDP_P3_SmallestSufficientTeam solver =
                new BitmaskDP_P3_SmallestSufficientTeam();
        String[] skills = {"java", "nodejs", "reactjs"};
        List<List<String>> people = Arrays.asList(
            Arrays.asList("java"),
            Arrays.asList("nodejs"),
            Arrays.asList("nodejs", "reactjs")
        );
        int[] dpTeam = solver.smallestSufficientTeam(skills, people);
        int[] dfsTeam = solver.smallestSufficientTeamPrunedDFS(skills, people);
        int[] greedyTeam = solver.greedySetCoverApprox(skills, people);
        System.out.println("Bitmask DP Team: " + Arrays.toString(dpTeam)
                + " valid=" + solver.verifiesCoverage(skills, people, dpTeam));
        System.out.println("Pruned DFS Team: " + Arrays.toString(dfsTeam));
        System.out.println("Greedy Approx Team: " + Arrays.toString(greedyTeam));
    }
}
