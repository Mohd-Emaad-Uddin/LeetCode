class Solution {

    private boolean helper(int i, int[] arr, int k) {
        if(k == 0)
            return true;
        
        if(i == arr.length-1)
            return (k == arr[i]);

        boolean pick = false;
        if(arr[i] <= k)
            pick = helper(i+1, arr, k-arr[i]);
        boolean notPick = helper(i+1, arr, k);

        return pick || notPick;
    }

    private boolean memoization(int i, int[] arr, int k, int[][] dp) {
        if(k == 0)
            return true;
        
        if(i == arr.length-1)
            return (k == arr[i]);
        
        if(dp[i][k] != -1)
            return dp[i][k] == 1;

        boolean pick = false;
        if(arr[i] <= k)
            pick = memoization(i+1, arr, k-arr[i], dp);
        boolean notPick = memoization(i+1, arr, k, dp);

        dp[i][k] = (pick || notPick) ? 1 : 0;

        return dp[i][k] == 1;
    }

    public boolean canPartition(int[] arr) {
        int n = arr.length;
        int totalSum = 0;
        for(int num: arr) {
            totalSum += num;
        }

        if(totalSum % 2 != 0)   
            return false;
        
        int target = totalSum/2;

        // return helper(0, arr, totalSum/2);
        int[][] dp = new int[n][target+1];
        for(int[] ar: dp){
            Arrays.fill(ar, -1);
        }

        return memoization(0, arr, target, dp);
    }
}