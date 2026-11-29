package hellointerview.intervals;

import java.util.ArrayList;
import java.util.List;

//@link - https://leetcode.com/problems/insert-interval/submissions/2205931768/
//      - https://www.hellointerview.com/learn/code/intervals/insert-interval
public class InsertInterval {
    public int[][] insertIntervals(int[][] intervals, int[] newInterval) {
        // Your code goes here
        return revise(intervals, newInterval);
    }

    private int[][] revise(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        List<int[]> merged = new ArrayList<>();
        int i=0;
        //no matter what, intervals with
        //starting less than newInterval, will
        //appear before.
        while (i < n && intervals[i][0] <= newInterval[0]) {
            merged.add(intervals[i]);
            i += 1;
        }

        if (merged.isEmpty() || merged.getLast()[1] < newInterval[0]) {
            merged.add(newInterval);
        } else {
            merged.getLast()[0] = Math.min(merged.getLast()[0], newInterval[0]);
            merged.getLast()[1] = Math.max(merged.getLast()[1], newInterval[1]);
        }

        while (i < n) {
            if (intervals[i][0] <= merged.getLast()[1]) {
                merged.getLast()[0] = Math.min(merged.getLast()[0], intervals[i][0]);
                merged.getLast()[1] = Math.max(merged.getLast()[1], intervals[i][1]);
            } else merged.add(intervals[i]);

            i += 1;
        }

        return merged.stream().toArray(int[][]::new);
    }
}
