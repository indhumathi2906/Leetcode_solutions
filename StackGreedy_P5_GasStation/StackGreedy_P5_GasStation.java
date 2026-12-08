package StackGreedy_P5_GasStation;

/**
 * LeetCode 134: Gas Station
 *
 * Given two integer arrays gas and cost along a circular route, return the unique starting
 * gas station index if you can travel around the circuit once clockwise, otherwise -1.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */
public class StackGreedy_P5_GasStation {

    public int canCompleteCircuit(int[] gas, int[] cost) {
        if (gas == null || cost == null || gas.length == 0 || gas.length != cost.length) {
            return -1;
        }
        return canCompleteGreedy(gas, cost);
    }

    // Approach 1: If starting at startIndex runs dry at i, no station in [startIndex..i] can succeed
    public int canCompleteGreedy(int[] gas, int[] cost) {
        int totalSurplus = 0;
        int currentTank = 0;
        int startIndex = 0;

        for (int i = 0; i < gas.length; i++) {
            int net = gas[i] - cost[i];
            totalSurplus += net;
            currentTank += net;
            if (currentTank < 0) {
                startIndex = i + 1;
                currentTank = 0;
            }
        }
        return totalSurplus >= 0 ? startIndex : -1;
    }

    // Approach 2: Starting immediately after the lowest cumulative fuel valley keeps tank >= 0
    public int canCompleteMinPrefix(int[] gas, int[] cost) {
        int n = gas.length;
        int spare = 0;
        int minSpare = Integer.MAX_VALUE;
        int minIndex = 0;

        for (int i = 0; i < n; i++) {
            spare += gas[i] - cost[i];
            if (spare < minSpare) {
                minSpare = spare;
                minIndex = i;
            }
        }
        return spare < 0 ? -1 : (minIndex + 1) % n;
    }

    public boolean verifyStartIndex(int[] gas, int[] cost, int start) {
        if (start < 0 || start >= gas.length) return false;
        int tank = 0;
        for (int step = 0; step < gas.length; step++) {
            int idx = (start + step) % gas.length;
            tank += gas[idx] - cost[idx];
            if (tank < 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        StackGreedy_P5_GasStation solver = new StackGreedy_P5_GasStation();
        int[] gas1 = {1, 2, 3, 4, 5};
        int[] cost1 = {3, 4, 5, 1, 2};
        int[] gas2 = {2, 3, 4};
        int[] cost2 = {3, 4, 3};
        int start = solver.canCompleteGreedy(gas1, cost1);
        System.out.println("Test 1 Greedy:     " + start + " (verified: " + solver.verifyStartIndex(gas1, cost1, start) + ")");
        System.out.println("Test 1 MinPrefix:  " + solver.canCompleteMinPrefix(gas1, cost1));
        System.out.println("Test 2 Impossible: " + solver.canCompleteCircuit(gas2, cost2));
    }
}
