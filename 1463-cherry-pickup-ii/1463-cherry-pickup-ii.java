class Solution {

    private int helper(int i, int j1, int j2, int n, int m, int[][] grid) {
        if(j1 < 0 || j2 < 0 || j1 >= m || j2 >= m)
            return (int)(-1e8);
        
        int curr = (j1 == j2) ? grid[i][j1] : grid[i][j1] + grid[i][j2];

        if(i == n-1) 
            return curr;
        
        int maxi = Integer.MIN_VALUE;

        for(int ro1=-1; ro1<=1; ro1++) {
            for(int ro2=-1; ro2<=1; ro2++) {
                maxi = Math.max(maxi, curr + helper(i+1, j1+ro1, j2+ro2, n, m, grid));
            }
        }

        return maxi;
    }

    private int memoization(int i, int j1, int j2, int n, int m, int[][] grid, int[][][] dp) {
        if(j1 < 0 || j2 < 0 || j1 >= m || j2 >= m)
            return (int)(-1e8);

        if(dp[i][j1][j2] != -1)
            return dp[i][j1][j2];
        
        int curr = (j1 == j2) ? grid[i][j1] : grid[i][j1] + grid[i][j2];

        if(i == n-1) 
            return curr;
        
        int maxi = Integer.MIN_VALUE;

        for(int ro1=-1; ro1<=1; ro1++) {
            for(int ro2=-1; ro2<=1; ro2++) {
                maxi = Math.max(maxi, curr + memoization(i+1, j1+ro1, j2+ro2, n, m, grid, dp));
            }
        }

        return dp[i][j1][j2] = maxi;
    }

    private int tabulation(int n, int m, int[][] grid, int[][][] dp) {
        for(int i=0; i<m; i++) {
            for(int j=0; j<m; j++) {
                if(i == j)
                    dp[n-1][i][j] = grid[n-1][i];
                else
                    dp[n-1][i][j] = grid[n-1][i] + grid[n-1][j];
            }
        }

        for(int i=n-2; i>=0; i--) {
            for(int j1=0; j1<m; j1++) {
                for(int j2=0; j2<m; j2++) {

                    int maxi = Integer.MIN_VALUE;
                    for(int ro1=-1; ro1<=1; ro1++) {
                        for(int ro2=-1; ro2<=1; ro2++) {
                            int value = 0;
                            if(j1 == j2)
                                value = grid[i][j1];
                            else
                                value = grid[i][j1] + grid[i][j2];
                            
                            if(j1+ro1 >= 0 && j1+ro1 < m && j2+ro2 >= 0 && j2+ro2 < m)
                                value += dp[i+1][j1+ro1][j2+ro2];
                            else
                                value += (int)(-1e8);

                            maxi = Math.max(maxi, value);
                        }
                        dp[i][j1][j2] = maxi;
                    }


                }
            }
        }

        return dp[0][0][m-1];
    }

    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        // return helper(0, 0, m-1, n, m, grid);

        int[][][] dp = new int[n][m][m];
        // for(int[][] mat: dp) {
        //     for(int[] arr: mat) {
        //         Arrays.fill(arr, -1);
        //     }
        // }

        // return memoization(0, 0, m-1, n, m, grid, dp);
        return tabulation(n, m, grid, dp);
    }
}