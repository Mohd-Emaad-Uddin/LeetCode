class Solution {

    private int helper(int i, int j, int n, int m, int[][] grid) {
        if(i == n-1 && j == m-1)
            return 1;
        if(i >= n || j >= m)
            return 0;
        
        if(grid[i][j] == 1)
            return 0;
        
        return helper(i, j+1, n, m, grid) + helper(i+1, j, n, m, grid);
    }

    private int memoization(int i, int j, int n, int m, int[][] grid, int[][] dp) {
        if(i == n-1 && j == m-1)
            return 1;
        if(i >= n || j >= m)
            return 0;

        if(dp[i][j] != -1)
            return dp[i][j];
        
        if(grid[i][j] == 1)
            return 0;
        
        return dp[i][j] = memoization(i, j+1, n, m, grid, dp) + memoization(i+1, j, n, m, grid, dp);

    }

    private int tabulation(int n, int m, int[][] grid, int[][] dp) {
        dp[n-1][m-1] = 1;

        for(int i=n-1; i>=0; i--) {
            for(int j=m-1; j>=0; j--) {
                if(grid[i][j] == 1)
                    dp[i][j] = 0;

                else if(i == n-1 && j == m-1)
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

    private int spaceOpt(int n, int m, int[][] grid) {
        int[] prev = new int[m];
        prev[m-1] = 1;

        for(int i=n-1; i>=0; i--) {
            int[] temp = new int[m];
            for(int j=m-1; j>=0; j--) {
                if(grid[i][j] == 1)
                    temp[j] = 0;

                else if(i == n-1 && j == m-1)
                    temp[j] = 1;
                else {
                    int down = 0, right = 0;
                    down = prev[j];
                    if(j < m-1) 
                        right = temp[j+1];

                    temp[j] = right + down;
                }
            }

            prev = temp;
        }

        return prev[0];

    }

    public int uniquePathsWithObstacles(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        if(grid[n-1][m-1] == 1)
            return 0;
        // return helper(0, 0, n, m, grid);

        int[][] dp = new int[n][m];
        for(int[] arr: dp) {
            Arrays.fill(arr, -1);
        }

        // return memoization(0, 0, n, m, grid, dp);
        // return tabulation(n, m, grid, dp);
        return spaceOpt(n, m, grid);
    }
}