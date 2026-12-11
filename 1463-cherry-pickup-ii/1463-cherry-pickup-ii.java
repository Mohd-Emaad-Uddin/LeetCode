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

    public int cherryPickup(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        // return helper(0, 0, m-1, n, m, grid);

        int[][][] dp = new int[n][m][m];
        for(int[][] mat: dp) {
            for(int[] arr: mat) {
                Arrays.fill(arr, -1);
            }
        }

        return memoization(0, 0, m-1, n, m, grid, dp);
    }
}