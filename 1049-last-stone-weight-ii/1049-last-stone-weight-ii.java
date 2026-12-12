class Solution {

    private int tabulation(int[] arr, int n, int k, boolean[][] dp) {
        for(int i=0; i<n; i++) {
            dp[i][0] = true;
        }

        if(arr[n-1] <= k)
            dp[n-1][arr[n-1]] = true;

        for(int i=n-2; i>=0; i--) {
            for(int tar=1; tar<=k; tar++) {
                boolean pick = false;
                if(arr[i] <= tar)
                    pick = dp[i+1][tar-arr[i]];
                boolean notPick = dp[i+1][tar];

                dp[i][tar] = (pick || notPick);
            }
        }

        int min = Integer.MAX_VALUE;
        for(int i=0; i<=k/2; i++) {
            if(dp[0][i]) {
                int s1 = i;
                int s2 = k-i;
                min = Math.min(min, Math.abs(s1 - s2));
            }
        }
        return min;
    }

    public int lastStoneWeightII(int[] arr) {
        int n = arr.length;
        int totalSum = 0;
        for(int num: arr) {
            totalSum += num;
        }
        boolean[][] dp = new boolean[n][totalSum+1];

        return tabulation(arr, n, totalSum, dp);
    }
}