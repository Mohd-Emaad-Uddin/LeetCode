class Solution {

    private int helper(int idx, int buy, int[] arr, int fee) {
        if(idx == arr.length)
            return 0;
            
        int profit = 0;
        if(buy == 1)
            profit = Math.max(-arr[idx] + helper(idx+1, 0, arr, fee), 0 + helper(idx+1, 1, arr, fee));
        else
            profit = Math.max(arr[idx] + helper(idx+1, 1, arr, fee) - fee, 0 + helper(idx+1, 0, arr, fee));
        
        return profit;
    }

    private int memo(int idx, int buy, int[] arr, int fee, int[][] dp) {
        if(idx == arr.length)
            return 0;

        if(dp[idx][buy] != -1)
            return dp[idx][buy];

        int profit = 0;
        if(buy == 1)
            profit = Math.max(-arr[idx] + memo(idx+1, 0, arr, fee, dp), 0 + memo(idx+1, 1, arr, fee, dp));
        else
            profit = Math.max(arr[idx] + memo(idx+1, 1, arr, fee, dp) - fee, 0 + memo(idx+1, 0, arr, fee, dp));
        
        return dp[idx][buy] = profit;
    }

    private int tabu(int n, int[] arr, int fee, int[][] dp) {
        for(int idx=n-1; idx>=0; idx--) {
            for(int buy=0; buy<=1; buy++) {
                int profit = 0;
                if(buy == 1)
                    profit = Math.max(-arr[idx] + dp[idx+1][0], 0 + dp[idx+1][1]);
                else
                    profit = Math.max(arr[idx] + dp[idx+1][1] - fee, 0 + dp[idx+1][0]);
                
                dp[idx][buy] = profit;
            }
        }

        return dp[0][1];
    }

    private int spaceOpt(int n, int[] arr, int fee) {
        int[] prev = new int[2];
        for(int idx=n-1; idx>=0; idx--) {
            int[] curr = new int[2];
            for(int buy=0; buy<=1; buy++) {
                int profit = 0;
                if(buy == 1)
                    profit = Math.max(-arr[idx] + prev[0], 0 + prev[1]);
                else
                    profit = Math.max(arr[idx] + prev[1] - fee, 0 + prev[0]);
                
                curr[buy] = profit;
            }
            prev = curr;
        }

        return prev[1];
    }

    public int maxProfit(int[] arr, int fee) {
        int n = arr.length;
        // return helper(0, 1, arr, fee);
        // int[][] dp = new int[n][2];
        // for(int[] ar: dp) {
        //     Arrays.fill(ar, -1);
        // }
        // return memo(0, 1, arr, fee, dp);

        // int[][] dp = new int[n+1][2];
        // return tabu(n, arr, fee, dp);
        return spaceOpt(n, arr, fee);
    }
}