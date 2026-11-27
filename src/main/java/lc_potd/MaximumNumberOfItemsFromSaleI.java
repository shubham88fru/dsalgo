package lc_potd;

//@link - https://leetcode.com/problems/maximum-number-of-items-from-sale-i/?
//@check - https://www.youtube.com/watch?v=2BeIDxoeY5E
public class MaximumNumberOfItemsFromSaleI {
    public int maximumSaleItems(int[][] items, int budget) {
        return miksSol(items, budget);
    }

    private int miksSol(int[][] items, int budget) {
        int n = items.length;
        int[] copies = new int[n];
        int cheapestPrice = Integer.MAX_VALUE;

        for (int i=0; i<n; i++) {
            int cnt = 0;
            for (int j=0; j<n; j++) {
                if (i == j) continue;
                if (items[j][0]%items[i][0] == 0) cnt += 1;
            }
            copies[i] = cnt;
            cheapestPrice = Math.min(items[i][1], cheapestPrice);
        }
        Integer[][] memo = new Integer[n+1][budget+1];
        return dp(n, budget, items, copies, cheapestPrice, memo);
    }

    private int dp(int n, int budget, int[][] items, int[] copies, int cheapestPrice, Integer[][] memo) {
        if (n == 0) {
            return budget/cheapestPrice; // as many cheapest items we can buy.
        }

        if (memo[n-1][budget] != null) return memo[n-1][budget];

        int take = Integer.MIN_VALUE;
        if (items[n-1][1] <= budget) {
            take = 1 + copies[n-1] + dp(n-1, budget-items[n-1][1], items, copies, cheapestPrice, memo);
        }

        int notTake = dp(n-1, budget, items, copies, cheapestPrice, memo);

        memo[n-1][budget] = Math.max(take, notTake);
        return memo[n-1][budget];
    }
}
