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
            // Closing boundary at endIdx + 1 cancels `seats` starting immediately after endIdx
            if (endIdx + 1 < n) {
                result[endIdx + 1] -= seats;
            }
        }

        // Cumulative prefix sum reconstructs exact per-flight totals from delta markers in O(N)
        for (int i = 1; i < n; i++) {
            result[i] += result[i - 1];
        }
        return result;
    }

    /**
     * Approach 2: Sparse Event TreeMap Sweep (Optimal When `N >> Bookings`).
     * Supports billions of flight IDs if querying only booked breakpoints or small ranges.
     */
    public int[] corpFlightBookingsSparse(int[][] bookings, int n) {
        TreeMap<Integer, Integer> events = new TreeMap<>();
        for (int[] b : bookings) {
            events.merge(b[0] - 1, b[2], Integer::sum);
            if (b[1] < n) {
                events.merge(b[1], -b[2], Integer::sum);
            }
        }
        int[] ans = new int[n];
        int running = 0;
        for (int i = 0; i < n; i++) {
            running += events.getOrDefault(i, 0);
            ans[i] = running;
        }
        return ans;
    }

    /**
     * Approach 3: Point-Query Binary Indexed Tree (Fenwick Range-Update Variant).
     * Useful when flight queries are interleaved dynamically with online booking updates.
     */
    public static class RangeUpdateBIT {
        private final int n;
        private final int[] bit;

        public RangeUpdateBIT(int n) {
            this.n = n;
            this.bit = new int[n + 2];
        }

        public void rangeAdd(int l1Based, int r1Based, int delta) {
            add(l1Based, delta);
            add(r1Based + 1, -delta);
        }

        private void add(int idx, int val) {
            for (int i = idx; i <= n; i += i & -i) bit[i] += val;
        }

        public int queryFlight(int flight1Based) {
            int sum = 0;
            for (int i = flight1Based; i > 0; i -= i & -i) sum += bit[i];
            return sum;
        }
    }

    /**
     * Helper: Find the 1-indexed flight ID experiencing peak total seat reservations.
     */
    public int peakBookedFlight(int[][] bookings, int n) {
        int[] totals = corpFlightBookings(bookings, n);
        int bestIdx = 0;
        for (int i = 1; i < n; i++) {
            if (totals[i] > totals[bestIdx]) {
                bestIdx = i;
            }
        }
        return bestIdx + 1;
    }

    public static void main(String[] args) {
        SubarrayHash_P5_CorporateFlightBookings solver =
                new SubarrayHash_P5_CorporateFlightBookings();
        int[][] bookings = {{1, 2, 10}, {2, 3, 20}, {2, 5, 25}};
        System.out.println("Difference Array (n=5): "
                + Arrays.toString(solver.corpFlightBookings(bookings, 5)));
        System.out.println("Sparse Sweep (n=5): "
                + Arrays.toString(solver.corpFlightBookingsSparse(bookings, 5)));

        RangeUpdateBIT onlineBit = new RangeUpdateBIT(5);
        for (int[] b : bookings) onlineBit.rangeAdd(b[0], b[1], b[2]);
        System.out.println("Online BIT Query Flight 2: " + onlineBit.queryFlight(2)
                + ", Peak Flight=" + solver.peakBookedFlight(bookings, 5));
    }
}
