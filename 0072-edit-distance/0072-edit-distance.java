class Solution {

    private int helper(int i, int j, String s1, String s2) {
        if(i < 0)
            return j+1;

        if(j < 0)
            return i+1;
            
        if(s1.charAt(i) == s2.charAt(j)) 
            return 0 + helper(i-1, j-1, s1, s2);
        
        int insert = helper(i, j-1, s1, s2);
        int delete = helper(i-1, j, s1, s2);
        int replace = helper(i-1, j-1, s1, s2);
        
        return 1 + Math.min(insert, Math.min(delete, replace));
    }

    private int memo(int i, int j, String s1, String s2, int[][] dp) {
        if(i < 0)
            return j+1;

        if(j < 0)
            return i+1;

        if(dp[i][j] != -1)
            return dp[i][j];

        if(s1.charAt(i) == s2.charAt(j)) 
            return dp[i][j] = 0 + memo(i-1, j-1, s1, s2, dp);
        
        int insert = memo(i, j-1, s1, s2, dp);
        int delete = memo(i-1, j, s1, s2, dp);
        int replace = memo(i-1, j-1, s1, s2, dp);
        
        return dp[i][j] = 1 + Math.min(insert, Math.min(delete, replace));
    }

    public int minDistance(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // return helper(n-1, m-1, s1, s2);
        int[][] dp = new int[n][m];
        for(int[] arr: dp) {
            Arrays.fill(arr, -1);
        }
        return memo(n-1, m-1, s1, s2, dp);
    }
}