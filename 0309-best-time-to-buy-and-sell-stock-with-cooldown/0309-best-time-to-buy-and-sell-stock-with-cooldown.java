class Solution {

    private int helper(int idx, int buy, int[] arr) {
        if(idx >= arr.length)
            return 0;
        
        int profit = 0;
        if(buy == 1) 
            profit = Math.max(-arr[idx] + helper(idx+1, 0, arr), 0 + helper(idx+1, 1, arr));
        else 
            profit = Math.max(arr[idx] + helper(idx+2, 1, arr), 0 + helper(idx+1, 0, arr));

        return profit;
    }

    private int memo(int idx, int buy, int[] arr, int[][] dp) {
        if(idx >= arr.length)
            return 0;
 
        if(dp[idx][buy] != -1)
            return dp[idx][buy];
        
        int profit = 0;
        if(buy == 1) 
            profit = Math.max(-arr[idx] + memo(idx+1, 0, arr, dp), 0 + memo(idx+1, 1, arr, dp));
        else 
            profit = Math.max(arr[idx] + memo(idx+2, 1, arr, dp), 0 + memo(idx+1, 0, arr, dp));

        return dp[idx][buy] = profit;
    }

    private int tabu(int n, int[] arr, int[][] dp) {
        for(int idx=n-1; idx>=0; idx--) {
            for(int buy=0; buy<=1; buy++) {
                int profit = 0;
                if(buy == 1) 
                    profit = Math.max(-arr[idx] + dp[idx+1][0], 0 + dp[idx+1][1]);
                else 
                    profit = Math.max(arr[idx] + dp[idx+2][1], 0 + dp[idx+1][0]);

                dp[idx][buy] = profit;
            }
        }

        return dp[0][1];
    }

    public int maxProfit(int[] arr) {
        int n = arr.length;
        // return helper(0, 1, arr);
        // int[][] dp = new int[n][2];
        // for(int[] ar: dp) {
        //     Arrays.fill(ar, -1);
        // }
        // return memo(0, 1, arr, dp);
        int[][] dp = new int[n+2][2];
        return tabu(n, arr, dp);
    }
}