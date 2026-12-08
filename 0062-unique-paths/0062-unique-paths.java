class Solution {

    private int helper(int i, int j, int n, int m) {
        if(i == n-1 && j == m-1) {
            return 1;
        }

        if(i < 0 || j < 0 || i >= n || j >= m)
            return 0;
        
        return helper(i, j+1, n, m) + helper(i+1, j, n, m);
    }

    private int memoization(int i, int j, int n, int m, int[][] dp) {
        if(i == n-1 && j == m-1) {
            return 1;
        }

        if(i < 0 || j < 0 || i >= n || j >= m)
            return 0;

        if(dp[i][j] != -1)
            return dp[i][j];
        
        return dp[i][j] = memoization(i, j+1, n, m, dp) + memoization(i+1, j, n, m, dp);

    }

    private int tabulation(int n, int m, int[][] dp) {
        dp[n-1][m-1] = 1;

        for(int i=n-1; i>=0; i--) {
            for(int j=m-1; j>=0; j--) {
                if(i == n-1 && j == m-1)
                    dp[i][j] = 1;
                else {
                    int down = 0, right = 0;
                    if(i < n-1)
                        down = dp[i+1][j];
                    if(j < m-1) 
                        right = dp[i][j+1];

                    dp[i][j] = right + down;
                }
            }
        }

        return dp[0][0];
    }

    private int spaceOpt(int n, int m) {
        int[] prev = new int[m];
        prev[m-1] = 0;

        for(int i=n-1; i>=0; i--) {
            int[] temp = new int[m];
            for(int j=m-1; j>=0; j--) {
                if(i == n-1 && j == m-1)
                    temp[j] = 1;
                else {
                    int down = 0, right = 0;
                    down = prev[j];
                    if(j < m-1)
                        right = temp[j+1];

                    temp[j] = down + right;
                }
            }

            prev = temp;
        }

        return prev[0];
    }

    public int uniquePaths(int n, int m) {
        int[][] dp = new int[n][m];
        // for(int[] arr: dp) {
        //     Arrays.fill(arr, -1);
        // }

        // return helper(0, 0, n, m);
        // return memoization(0, 0, n, m, dp);
        // return tabulation(n, m, dp);
        return spaceOpt(n, m);
    }
}