package hellointerview.intervals;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

//@link - https://leetcode.com/problems/employee-free-time/
//      - https://www.hellointerview.com/learn/code/intervals/employee-free-time
public class EmployeeFreeTime {
    public int[][] employeeFreeTime(int[][][] schedule) {
        return pass1(schedule);
    }

    private int[][] pass1(int[][][] schedule) {
        List<int[]> comb = new ArrayList<>();

        for (int[][] sched: schedule) {
            for (int[] sch: sched) comb.add(sch);
        }

        Comparator<int[]> cmp = (i1, i2) -> i1[0]-i2[0];
        Collections.sort(comb, cmp);

        List<int[]> merged = new ArrayList<>();
        merged.add(comb.get(0));
        for (int i=1; i<comb.size(); i++) {
            int pEnd = merged.getLast()[1];
            int cStart = comb.get(i)[0];
            if (pEnd >= cStart) {
                merged.getLast()[1] = Math.max(pEnd, comb.get(i)[1]);
            } else merged.add(comb.get(i));
        }

        List<int[]> ans = new ArrayList<>();
        for (int i=1; i<merged.size(); i++) {
            ans.add(new int[]{merged.get(i-1)[1], merged.get(i)[0]});
        }

        return ans.toArray(int[][]::new);
    }
}
