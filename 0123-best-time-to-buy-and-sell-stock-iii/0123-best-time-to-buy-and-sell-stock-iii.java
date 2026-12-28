class Solution {

    private int helper(int idx, int[] arr, int buy, int cap) {
        if(cap == 0)
            return 0;
        if(idx == arr.length)
            return 0;

        if(buy == 1)
            return Math.max(-arr[idx] + helper(idx+1, arr, 0, cap), 0 + helper(idx+1, arr, 1, cap));
        else
            return Math.max(arr[idx] + helper(idx+1, arr, 1, cap-1), 0 + helper(idx+1, arr, 0, cap));
    }

    private int memo(int idx, int[] arr, int buy, int cap, int[][][] dp) {
        if(cap == 0)
            return 0;
        if(idx == arr.length)
            return 0;

        if(dp[idx][buy][cap] != -1)
            return dp[idx][buy][cap];

        if(buy == 1)
            return dp[idx][buy][cap] = Math.max(-arr[idx] + memo(idx+1, arr, 0, cap, dp), 0 + memo(idx+1, arr, 1, cap, dp));
        else
            return dp[idx][buy][cap] = Math.max(arr[idx] + memo(idx+1, arr, 1, cap-1, dp), 0 + memo(idx+1, arr, 0, cap, dp));
    }

    private int tabu(int n, int[] arr, int[][][] dp) {
        for(int idx=n-1; idx>=0; idx--) {
            for(int buy=0; buy<=1; buy++) {
                for(int cap=1; cap<=3; cap++) {
                    if(buy == 1)
                        dp[idx][buy][cap] = Math.max(-arr[idx] + dp[idx+1][0][cap], 0 + dp[idx+1][1][cap]);
                    else
                        dp[idx][buy][cap] = Math.max(arr[idx] + dp[idx+1][1][cap-1], 0 + dp[idx+1][0][cap]);
                }
            }
        }

        return dp[0][1][2];
    }

    public int maxProfit(int[] arr) {
        int n = arr.length;
        // return helper(0, arr, 1, 2);
        // int[][][] dp = new int[n][2][3];
        // for(int[][] mat: dp) {
        //     for(int[] ar: mat) {
        //         Arrays.fill(ar, -1);
        //     }
        // }
        // return memo(0, arr, 1, 2, dp);

        int[][][] dp = new int[n+1][2][4];
        return tabu(n, arr, dp);
    }
}