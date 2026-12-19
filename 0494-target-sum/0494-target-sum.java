class Solution {

    private int helper(int idx, int k, int[] arr) {
        if(idx == 0) {
            if(k == 0 && arr[0] == 0)
                return 2;
            if(k == 0 || arr[0] == k)
                return 1;
            return 0;
        }

        int pick = 0;
        if(arr[idx] <= k)
            pick = helper(idx-1, k-arr[idx], arr);
        int notPick = helper(idx-1, k, arr);

        return pick + notPick;
    }

    private int memo(int idx, int k, int[] arr, int[][] dp) {
        if(idx == 0) {
            if(k == 0 && arr[0] == 0)
                return 2;
            if(k == 0 || arr[0] == k)
                return 1;
            return 0;
        }

        if(dp[idx][k] != -1)
            return dp[idx][k];

        int pick = 0;
        if(arr[idx] <= k)
            pick = memo(idx-1, k-arr[idx], arr, dp);
        int notPick = memo(idx-1, k, arr, dp);

        return dp[idx][k] = pick + notPick;
    }

    public int findTargetSumWays(int[] arr, int target) {
        int n = arr.length;

        int sum = 0;
        for(int num: arr) {
            sum += num;
        }

        if(Math.abs(target) > sum)
            return 0;
        if((sum - target) % 2 != 0)
            return 0;
        
        int k = (sum - target) / 2;
        // return helper(n-1, k, arr);
        int[][] dp = new int[n][k+1];
        for(int[] ar: dp) {
            Arrays.fill(ar, -1);
        }

        return memo(n-1, k, arr, dp);
    }
}