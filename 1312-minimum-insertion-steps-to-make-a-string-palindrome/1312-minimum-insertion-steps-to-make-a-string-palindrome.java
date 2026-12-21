class Solution {

    private int helper(int i, int j, String s) {
        if(i > j)
            return 0;
        
        if(i == j)
            return 1;

        if(s.charAt(i) == s.charAt(j))
            return 2 + helper(i+1, j-1, s);
        
        return Math.max(helper(i, j-1, s), helper(i+1, j, s));
    }
    
    private int memo(int i, int j, String s, int[][] dp) {
        if(i > j)
            return 0;
        
        if(i == j)
            return 1;

        if(dp[i][j] != -1)
            return dp[i][j];

        if(s.charAt(i) == s.charAt(j))
            return dp[i][j] = 2 + memo(i+1, j-1, s, dp);
        
        return dp[i][j] = Math.max(memo(i, j-1, s, dp), memo(i+1, j, s, dp));
    }

    public int minInsertions(String s) {
        int n = s.length();
        // return n - helper(0, n-1, s);

        int[][] dp = new int[n][n];
        for(int[] arr: dp) {
            Arrays.fill(arr, -1);
        }
        return n - memo(0, n-1, s, dp);
    }
}