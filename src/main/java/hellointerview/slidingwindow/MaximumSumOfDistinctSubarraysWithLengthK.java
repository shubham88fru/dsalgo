package hellointerview.slidingwindow;

import java.util.HashMap;
import java.util.Map;

//@link - https://leetcode.com/problems/maximum-sum-of-distinct-subarrays-with-length-k/
//      - https://www.hellointerview.com/learn/code/sliding-window/maximum-sum-of-distinct-subarrays-with-length-k
public class MaximumSumOfDistinctSubarraysWithLengthK {
    public long maximumSubarraySum(int[] nums, int k) {
        return best(nums, k);
    }

    private long best(int[] nums, int k) {
        int l=0, r=0, n = nums.length;
        long rs = 0, maxSum = Integer.MIN_VALUE;
        Map<Integer, Integer> mp = new HashMap<>();

        while (r < n) {
            while (r < n && r-l < k && !mp.containsKey(nums[r])) {
                mp.put(nums[r], r);
                rs += (long)nums[r];
                r += 1;
            }

            if (r-l >= k) {
                maxSum = Math.max(maxSum, rs);
            }

            rs -= nums[l];
            mp.remove(nums[l]);
            l += 1;
        }

        return maxSum == Integer.MIN_VALUE ? 0: maxSum;
    }
}
