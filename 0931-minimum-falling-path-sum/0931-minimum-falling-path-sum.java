class Solution {

    private int helper(int row, int col, int n, int[][] mat) {
        if(row == n-1 && col >= 0 && col < n)
            return mat[row][col];

        int below = Integer.MAX_VALUE, left = Integer.MAX_VALUE, right = Integer.MAX_VALUE;
        if(row + 1 < n)
            below = helper(row + 1, col, n, mat);
        if(row + 1 < n && col-1 >= 0)
            left = helper(row+1, col-1, n, mat);
        if(row + 1 < n && col + 1 < n)
            right = helper(row+1, col+1, n, mat);

        return mat[row][col] + Math.min(below, Math.min(left, right));
    }

    private int memoization(int row, int col, int n, int[][] mat, int[][] dp) {
        if(row == n-1 && col >= 0 && col < n)
            return mat[row][col];
        
        if(dp[row][col] != -1)
            return dp[row][col];

        int below = Integer.MAX_VALUE, left = Integer.MAX_VALUE, right = Integer.MAX_VALUE;
        if(row + 1 < n)
            below = memoization(row + 1, col, n, mat, dp);
        if(row + 1 < n && col-1 >= 0)
            left = memoization(row+1, col-1, n, mat, dp);
        if(row + 1 < n && col + 1 < n)
            right = memoization(row+1, col+1, n, mat, dp);

        return dp[row][col] = mat[row][col] + Math.min(below, Math.min(left, right));

    }

    private int tabulation(int n, int[][] mat, int[][] dp) {
        for(int i=0; i<n; i++) {
            dp[n-1][i] = mat[n-1][i];
        }

        for(int i=n-2; i>=0; i--) {
            for(int j=n-1; j>=0; j--) {
                if(i == n-1 && j >= 0 && j < n)
                    dp[i][j] = mat[i][j];
                else {
                    int below = Integer.MAX_VALUE, left = Integer.MAX_VALUE, right = Integer.MAX_VALUE;
                    if(i+1 < n)
                        below = dp[i+1][j];
                    if(i+1 < n && j-1 >= 0)
                        left = dp[i+1][j-1];
                    if(i+1 < n && j+1 < n)
                        right = dp[i+1][j+1];

                    dp[i][j] = mat[i][j] + Math.min(below, Math.min(left, right));
                }
            }
        }

        int min = Integer.MAX_VALUE;
        for(int i=0; i<n; i++) {
            min = Math.min(min, dp[0][i]);
        }

        return min;
    }

    public int minFallingPathSum(int[][] mat) {
        int min = Integer.MAX_VALUE;
        int n = mat.length;
        int[][] dp = new int[n][n];

        // for(int[] arr: dp) {
        //     Arrays.fill(arr, -1);
        // }

        // for(int i=0; i<n; i++) {
        //     // min = Math.min(min, helper(0, i, n, mat));
        //     // min = Math.min(min, memoization(0, i, n, mat, dp));
        // }

        min = Math.min(min, tabulation(n, mat, dp));

        return min;
    }
}