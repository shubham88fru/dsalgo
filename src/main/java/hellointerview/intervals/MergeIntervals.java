package hellointerview.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

//@link - https://leetcode.com/problems/merge-intervals/submissions/1914639746/
//      - https://www.hellointerview.com/learn/code/intervals/merge-intervals
public class MergeIntervals {
    public int[][] mergeIntervals(int[][] intervals) {
        return revise(intervals);
    }

    private int[][] revise(int[][] intervals) {
        int n = intervals.length;
        if (n == 0) return new int[0][0];
        Comparator<int[]> cmp = (i1, i2) -> i1[0] - i2[0];
        Arrays.sort(intervals, cmp);

        List<int[]> merged = new ArrayList<>();
        merged.add(intervals[0]);

        for (int i=1; i<n; i++) {
            if (intervals[i][0] <= merged.getLast()[1]) {
                merged.getLast()[1] = Math.max(merged.getLast()[1], intervals[i][1]);
            } else merged.add(intervals[i]);
        }

        return merged.toArray(int[][]::new);
    }
}
