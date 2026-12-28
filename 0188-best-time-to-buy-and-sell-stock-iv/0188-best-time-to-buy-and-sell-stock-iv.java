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

    public int maxProfit(int k, int[] arr) {
        int n = arr.length;
        // return helper(0, 0, arr, k);
        int[][] dp = new int[n][2*k];
        for(int[] ar: dp) {
            Arrays.fill(ar, -1);
        }
        return memo(0, 0, arr, k, dp);
    }
}