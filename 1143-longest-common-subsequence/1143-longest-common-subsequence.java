class Solution {

    private int helper(int i, int j, String s1, String s2) {
        if(i < 0 || j < 0) 
            return 0;

        if(s1.charAt(i) == s2.charAt(j))
            return 1 + helper(i-1, j-1, s1, s2);
        return 0 + Math.max(helper(i, j-1, s1, s2), helper(i-1, j, s1, s2));
    }

    private int memo(int i, int j, String s1, String s2, int[][] dp) {
        if(i < 0 || j < 0) 
            return 0;

        if(dp[i][j] != -1)
            return dp[i][j];

        if(s1.charAt(i) == (s2.charAt(j)))
            return dp[i][j] = 1 + memo(i-1, j-1, s1, s2, dp);
        return dp[i][j] = Math.max(memo(i, j-1, s1, s2, dp), memo(i-1, j, s1, s2, dp));
    }


    private int tabu(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        int[][] dp = new int[n+1][m+1];

        // for(int j=0; j<=m; j++) {
        //     dp[0][j] = 0;
        // }

        // for(int i=0; i<=n; i++) {
        //     dp[i][0] = 0;
        // }

        for(int i=1; i<=n; i++) {
            for(int j=1; j<=m; j++) {
                if(s1.charAt(i-1) == (s2.charAt(j-1)))
                    dp[i][j] = 1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
            }
        }

        return dp[n][m];
    }

    public int longestCommonSubsequence(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        // return helper(n-1, m-1, s1, s2);
        // int[][] dp = new int[n][m];
        // for(int[] arr: dp) {
        //     Arrays.fill(arr, -1);
        // }
        // return memo(n-1, m-1, s1, s2, dp);

        return tabu(s1, s2);
    }
}