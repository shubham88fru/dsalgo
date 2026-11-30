package hellointerview.intervals;

import java.util.Arrays;
import java.util.Comparator;

//@link - https://leetcode.com/problems/non-overlapping-intervals/
//      - https://www.hellointerview.com/learn/code/intervals/non-overlapping-intervals
public class NonOverlappingIntervals {
    public int nonOverlappingIntervals(int[][] intervals) {
        // return revise1(intervals);
        return revise2(intervals);
    }

    /**
     * Reasoning based on my greedy soln @see {@link ptrn.greedy.NonOverlappingIntervals}
     * @param intervals
     * @return
     */
    private int revise2(int[][] intervals) {
        Comparator<int[]> cmp = (i1, i2) -> i1[0] - i2[0];
        Arrays.sort(intervals, cmp);

        int cnt = 0;
        int pi = 0;
        for (int i=1; i<intervals.length; i++) {
            if (intervals[i][0] < intervals[pi][1]) {
                if (intervals[i][1] < intervals[pi][1]) pi = i;
                cnt += 1;
            } else pi = i;
        }

        return cnt;
    }
}
