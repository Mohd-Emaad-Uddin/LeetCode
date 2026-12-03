class Solution {

    private int helper(int idx, int[] arr) {
        if(idx == 0)
            return arr[0];
        if(idx < 0)
            return 0;
        
        int pick = helper(idx - 2, arr) + arr[idx];
        int notPick = helper(idx-1, arr);

        return Math.max(pick, notPick);
    }

    private int memoization(int idx, int[] arr, int[] dp) {
        if(idx == 0)
            return arr[0];
        
        if(idx < 0)
            return 0;
        
        if(dp[idx] != -1)
            return dp[idx];
        int pick = memoization(idx-2, arr, dp) + arr[idx];

        int notPick = memoization(idx-1, arr, dp);

        return dp[idx] = Math.max(pick, notPick);
    }

    public int rob(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        Arrays.fill(dp, -1);
        // return helper(n-1, arr);

        return memoization(n-1, arr, dp);
        // return tabulation(arr, dp);
    }
}