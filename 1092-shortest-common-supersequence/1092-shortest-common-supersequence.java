class Solution {

    private String tabu(int n, int m, String s1, String s2, int[][] dp) {
        for(int i=1; i<=n; i++) {
            for(int j=1; j<=m; j++) {
                if(s1.charAt(i-1) == s2.charAt(j-1))
                    dp[i][j] =  1 + dp[i-1][j-1];
                else
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
            }
        }

        StringBuilder sb = new StringBuilder();
        int i = n, j = m;
        while(i > 0 && j > 0) {
            if(s1.charAt(i-1) == s2.charAt(j-1)) {
                sb.append(s1.charAt(i-1));
                i = i-1;
                j = j-1;
            }
            else if(dp[i][j-1] > dp[i-1][j]) {
                sb.append(s2.charAt(j-1));
                j = j-1;
            }
            else {
                sb.append(s1.charAt(i-1));
                i = i-1;
            }
        }

        while(i > 0) {
            sb.append(s1.charAt(i-1));
            i = i-1;
        }

        while(j > 0) {
            sb.append(s2.charAt(j-1));
            j = j-1;
        }

        return sb.reverse().toString();
        // return dp[n][m];
    }

    public String shortestCommonSupersequence(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        // System.out.println(helper(n-1, m-1, s1, s2));
        int[][] dp = new int[n+1][m+1];

        // int len = tabu(n, m, s1, s2, dp);
        // System.out.println(n + m - len);
        return tabu(n, m, s1, s2, dp);
    }
}