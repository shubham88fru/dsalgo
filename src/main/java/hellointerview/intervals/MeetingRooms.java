package hellointerview.intervals;

import java.util.Arrays;
import java.util.Comparator;

//@link - https://leetcode.com/problems/meeting-rooms/
//      - https://www.hellointerview.com/learn/code/intervals/can-attend-meetings
public class MeetingRooms {
    public boolean canAttendMeetings(int[][] intervals) {
        return revise(intervals);
    }

    private boolean revise(int[][] intervals) {
        int n = intervals.length;

        Comparator<int[]> cmp = (i1, i2) -> i1[0] - i2[0];
        Arrays.sort(intervals, cmp);
        for (int i=1; i<n; i++) {
            if (intervals[i][0] < intervals[i-1][1]) return false;
        }

        return true;
    }
}
