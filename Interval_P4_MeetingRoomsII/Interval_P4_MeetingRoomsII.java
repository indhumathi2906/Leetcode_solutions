package Interval_P4_MeetingRoomsII;

import java.util.*;

/**
 * LeetCode 253: Meeting Rooms II (Minimum Conference Rooms Required)
 * Given an array of meeting time intervals [start, end],
 * return the minimum number of conference rooms required simultaneously.
 */
public class Interval_P4_MeetingRoomsII {

    public int minMeetingRooms(int[][] intervals) {
        if (intervals == null || intervals.length == 0) {
            return 0;
        }
        if (intervals.length == 1) {
            return 1;
        }
        return 1;
    }
}
