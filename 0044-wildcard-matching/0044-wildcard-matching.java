class Solution {

    private boolean helper(int i, int j, String s1, String s2) {
        if(i < 0 && j < 0)
            return true;
        
        if(j < 0 && i >= 0)
            return false;
        if(i < 0 && j >= 0) {
            for(int k=j; k>=0; k--) {
                if(s2.charAt(k) != '*')
                    return false;
            }

            return true;
        }

        if(s1.charAt(i) == s2.charAt(j) || s2.charAt(j) == '?')
            return helper(i-1, j-1, s1, s2);
        
        if(s2.charAt(j) == '*')
            return helper(i, j-1, s1, s2) || helper(i-1, j, s1, s2);
        
        return false;
    }

    private boolean memo(int i, int j, String s1, String s2, int[][] dp) {
        if(i < 0 && j < 0)
            return true;
        
        if(j < 0 && i >= 0)
            return false;
        if(i < 0 && j >= 0) {
            for(int k=j; k>=0; k--) {
                if(s2.charAt(k) != '*')
                    return false;
            }

            return true;
        }

        if(dp[i][j] != -1)
            return dp[i][j] == 1;

        if(s1.charAt(i) == s2.charAt(j) || s2.charAt(j) == '?') {
            dp[i][j] = memo(i-1, j-1, s1, s2, dp) ? 1 : 0;
            return dp[i][j] == 1;
        }
        
        if(s2.charAt(j) == '*') {
            dp[i][j] = (memo(i, j-1, s1, s2, dp) || memo(i-1, j, s1, s2, dp)) ? 1 : 0;
            return dp[i][j] == 1;
        }

        dp[i][j] = 0;
        return false;
    }

    public boolean isMatch(String s1, String s2) {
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