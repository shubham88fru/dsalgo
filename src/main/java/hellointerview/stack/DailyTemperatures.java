package hellointerview.stack;

import java.util.ArrayDeque;
import java.util.Deque;

//@link - https://leetcode.com/problems/daily-temperatures/
//      - https://www.hellointerview.com/learn/code/stack/daily-temperatures
public class DailyTemperatures {
    public int[] dailyTemperatures(int[] temps) {
        return revise(temps);
    }

    private int[] revise(int[] temperatures) {
        int n = temperatures.length;
        int[] ans = new int[n];

        Deque<Integer> stack = new ArrayDeque<>();

        for (int i=0; i<n; i++) {

            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peekFirst()]) {
                int j = stack.removeFirst();
                ans[j] = i-j;
            }
            stack.addFirst(i);

        }

        return ans;
    }
}
