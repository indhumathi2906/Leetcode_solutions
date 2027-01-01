package SubarrayHash_P5_CorporateFlightBookings;

import java.util.*;

/**
 * LeetCode 1109: Corporate Flight Bookings (1D Difference Array)
 * Given flight range bookings [first, last, seats], return total reserved seats
 * for each flight labeled 1..n.
 */
public class SubarrayHash_P5_CorporateFlightBookings {

    /**
     * Approach 1: In-Place Difference Array + Running Prefix Sweep.
     * Adds `+seats` at `first - 1` and `-seats` at `last` (if < n), using zero extra arrays.
     * Time Complexity: O(B + N), Space Complexity: O(1) beyond output array.
     */
    public int[] corpFlightBookings(int[][] bookings, int n) {
        if (n <= 0) return new int[0];
        int[] result = new int[n];
        if (bookings == null || bookings.length == 0) return result;

        for (int[] b : bookings) {
            int startIdx = b[0] - 1;
            int endIdx = b[1] - 1;
            int seats = b[2];
            result[startIdx] += seats;
            if (endIdx + 1 < n) {
                result[endIdx + 1] -= seats;
            }
        }

        for (int i = 1; i < n; i++) {
            result[i] += result[i - 1];
        }
        return result;
    }
}
