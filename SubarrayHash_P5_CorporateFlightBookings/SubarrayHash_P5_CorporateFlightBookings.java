package SubarrayHash_P5_CorporateFlightBookings;

import java.util.*;

/**
 * LeetCode 1109: Corporate Flight Bookings (1D Difference Array)
 * Given flight range bookings [first, last, seats], return total reserved seats
 * for each flight labeled 1..n.
 */
public class SubarrayHash_P5_CorporateFlightBookings {

    public int[] corpFlightBookings(int[][] bookings, int n) {
        if (n <= 0) return new int[0];
        int[] answer = new int[n];
        if (bookings == null || bookings.length == 0) return answer;
        return answer;
    }
}
