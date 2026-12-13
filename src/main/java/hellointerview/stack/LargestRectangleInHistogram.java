package hellointerview.stack;

import java.util.ArrayDeque;
import java.util.Deque;

//@link - https://leetcode.com/problems/largest-rectangle-in-histogram/
//      - https://www.hellointerview.com/learn/code/stack/largest-rectangle-in-histogram
public class LargestRectangleInHistogram {
    public int largestRectangleArea(int[] heights) {
        // return brute(heights);
        return optimal(heights);
    }

    private int optimal(int[] heights) {
        int n = heights.length, maxArea = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i=0; i<n; i++) {
            while (!stack.isEmpty() && heights[i] < heights[stack.peekFirst()]) {
                int rb = i;
                int height = heights[stack.removeFirst()];
                int lb = stack.isEmpty() ? -1: stack.peekFirst();

                maxArea = Math.max(maxArea, (rb-lb-1)*height);
            }
            stack.addFirst(i);
        }

        while (!stack.isEmpty()) {
            int rb = n;
            int height = heights[stack.removeFirst()];
            int lb = stack.isEmpty() ? -1: stack.peekFirst();

            maxArea = Math.max(maxArea, (rb-lb-1)*height);
        }

        return maxArea;
    }

    private int brute(int[] heights) {
        int n = heights.length, maxArea = 0;

        for (int i=0; i<n; i++) {
            int lb = i;
            while (lb >= 0 && heights[lb] >= heights[i]) {
                lb -= 1;
            }

            int rb = i;
            while (rb < n && heights[rb] >= heights[i]) {
                rb += 1;
            }

            maxArea = Math.max(maxArea, (rb-lb-1)*heights[i]);
        }

        return maxArea;
    }
}
