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
            // Strict '<' frees rooms ending at exact timestamp before new starts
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
            // Reuse the earliest-freeing room if it ended on or before meeting[0]
            if (!minHeap.isEmpty() && minHeap.peek() <= meeting[0]) {
                minHeap.poll();
            }
            minHeap.offer(meeting[1]);
        }
        return minHeap.size();
    }

    /**
     * Approach 3: Sweep-Line Event Delta Map (TreeMap Difference Sweep).
     * +1 at start, -1 at end; handles arbitrary integer timestamps cleanly.
     */
    public int minMeetingRoomsSweepLine(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;
        TreeMap<Integer, Integer> events = new TreeMap<>();
        for (int[] iv : intervals) {
            events.merge(iv[0], 1, Integer::sum);
            events.merge(iv[1], -1, Integer::sum);
        }

        int active = 0;
        int peak = 0;
        for (int delta : events.values()) {
            active += delta;
            peak = Math.max(peak, active);
        }
        return peak;
    }

    /**
     * Helper: Determine if a single conference room can host every meeting (LeetCode 252).
     */
    public boolean canAttendAllMeetings(int[][] intervals) {
        return minMeetingRooms(intervals) <= 1;
    }

    public static void main(String[] args) {
        Interval_P4_MeetingRoomsII solver = new Interval_P4_MeetingRoomsII();
        int[][] meetings = {{0, 30}, {5, 10}, {15, 20}};
        int[][] singleRoom = {{7, 10}, {2, 4}};
        System.out.println("Two-Pointer Sweep Rooms: " + solver.minMeetingRooms(meetings));
        System.out.println("Min-Heap Rooms: " + solver.minMeetingRoomsHeap(meetings));
        System.out.println("TreeMap Sweep Rooms: " + solver.minMeetingRoomsSweepLine(meetings));
        System.out.println("Can attend all [[7,10],[2,4]]: "
                + solver.canAttendAllMeetings(singleRoom));
    }
}
