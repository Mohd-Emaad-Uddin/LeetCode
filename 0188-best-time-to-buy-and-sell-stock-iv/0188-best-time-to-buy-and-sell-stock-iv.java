class Solution {

    private int helper(int idx, int transNo, int[] arr, int k) {
        if(idx == arr.length || transNo == 2*k)
            return 0;
        if(transNo % 2 == 0) // buy
            return Math.max(-arr[idx] + helper(idx+1, transNo+1, arr, k), 0 + helper(idx+1, transNo, arr, k));
        else  // sell
            return Math.max(arr[idx] + helper(idx+1, transNo+1, arr, k), 0 + helper(idx+1, transNo, arr, k));
    }

    private int memo(int idx, int transNo, int[] arr, int k, int[][] dp) {
        if(idx == arr.length || transNo == 2*k)
            return 0;
        if(dp[idx][transNo] != -1)
            return dp[idx][transNo];

        if(transNo % 2 == 0) // buy
            return dp[idx][transNo] = Math.max(-arr[idx] + memo(idx+1, transNo+1, arr, k, dp), 0 + memo(idx+1, transNo, arr, k, dp));
        else  // sell
            return dp[idx][transNo] = Math.max(arr[idx] + memo(idx+1, transNo+1, arr, k, dp), 0 + memo(idx+1, transNo, arr, k, dp));
    }

    private int tabu(int n, int[] arr, int k, int[][] dp) {
        for(int idx=n-1; idx>=0; idx--) {
            for(int transNo=2*k-1; transNo>=0; transNo--) {
                if(transNo % 2 == 0) // buy
                    dp[idx][transNo] = Math.max(-arr[idx] + dp[idx+1][transNo+1], 0 + dp[idx+1][transNo]);
                else  // sell
                    dp[idx][transNo] = Math.max(arr[idx] + dp[idx+1][transNo+1], 0 + dp[idx+1][transNo]);
            }
        }

        return dp[0][0];
    } 
      
    private int spaceOpt(int n, int[] arr, int k, int[][] dp) {
        int[] prev = new int[2*k+1];
        for(int idx=n-1; idx>=0; idx--) {
            int[] curr = new int[2*k+1];
            for(int transNo=2*k-1; transNo>=0; transNo--) {
                if(transNo % 2 == 0) // buy
                    curr[transNo] = Math.max(-arr[idx] + prev[transNo+1], 0 + prev[transNo]);
                else  // sell
                    curr[transNo] = Math.max(arr[idx] + prev[transNo+1], 0 + prev[transNo]);
            }
            prev = curr;
        }

        return prev[0];
    }       

    public int maxProfit(int k, int[] arr) {
        int n = arr.length;
        // return helper(0, 0, arr, k);
        // int[][] dp = new int[n][2*k];
        // for(int[] ar: dp) {
        //     Arrays.fill(ar, -1);
        // }
        // return memo(0, 0, arr, k, dp);
        int[][] dp = new int[n+1][2*k+1];
        // return tabu(n, arr, k, dp);
        return spaceOpt(n, arr, k, dp);
    }
}