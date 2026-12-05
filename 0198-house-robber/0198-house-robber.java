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

        int notPick = memoization(idx-1, arr, dp) + 0;

        return dp[idx] = Math.max(pick, notPick);
    }

    private int tabulation(int[] arr, int[] dp) {
        int n = arr.length;
        dp[0] = arr[0];

        for(int i=1; i<n; i++) {
            int pick = arr[i];
            if(i > 1)
                pick += dp[i-2];
            int notPick = 0 + dp[i-1];

            dp[i] = Math.max(pick, notPick);
        }

        return dp[n-1];
    }

    private int spaceOpt(int[] arr) {
        int prev2 = 0, prev1 = arr[0];
        int n = arr.length;

        for(int i=1; i<n; i++) {
            int pick = arr[i] + prev2;
            int notPick = 0 + prev1;

            int curr = Math.max(pick, notPick);

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public int rob(int[] arr) {
        int n = arr.length;
        int[] dp = new int[n];
        // Arrays.fill(dp, -1);
        // return helper(n-1, arr);

        // return memoization(n-1, arr, dp);
        // return tabulation(arr, dp);
        return spaceOpt(arr);
    }
}