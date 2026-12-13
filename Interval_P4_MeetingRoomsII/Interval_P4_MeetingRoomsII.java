package Interval_P4_MeetingRoomsII;

import java.util.*;

/**
 * LeetCode 253: Meeting Rooms II (Minimum Conference Rooms Required)
 * Given an array of meeting time intervals [start, end],
 * return the minimum number of conference rooms required simultaneously.
 */
public class Interval_P4_MeetingRoomsII {

    /**
     * Approach 1: Chronological Two-Pointer Sweep (Sorted Starts & Ends).
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int minMeetingRooms(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int n = intervals.length;
        int[] starts = new int[n];
        int[] ends = new int[n];
        for (int i = 0; i < n; i++) {
            starts[i] = intervals[i][0];
            ends[i] = intervals[i][1];
        }
        Arrays.sort(starts);
        Arrays.sort(ends);

        int rooms = 0;
        int maxRooms = 0;
        int sPtr = 0, ePtr = 0;
        while (sPtr < n) {
            if (starts[sPtr] < ends[ePtr]) {
                rooms++;
                maxRooms = Math.max(maxRooms, rooms);
                sPtr++;
            } else {
                rooms--;
                ePtr++;
            }
        }
        return maxRooms;
    }

    /**
     * Approach 2: Min-Heap Tracking Earliest Ending Occupied Room.
     * Time Complexity: O(N log N), Space Complexity: O(N).
     */
    public int minMeetingRoomsHeap(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        int[][] copy = Arrays.copyOf(intervals, intervals.length);
        Arrays.sort(copy, Comparator.comparingInt(a -> a[0]));

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int[] meeting : copy) {
            if (!minHeap.isEmpty() && minHeap.peek() <= meeting[0]) {
                minHeap.poll();
            }
            minHeap.offer(meeting[1]);
        }
        return minHeap.size();
    }
}
