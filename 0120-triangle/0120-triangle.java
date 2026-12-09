class Solution {

    private int helper(int row, int col, int n, List<List<Integer>> tri) {
        if(row == n-1 && col >= 0 && col < tri.get(row).size())
            return tri.get(row).get(col);
        
        int down = Integer.MAX_VALUE;
        int downNext = Integer.MAX_VALUE;
        if(row + 1 < n)
            down = helper(row+1, col, n, tri);
        if(row + 1 < n && col + 1 < tri.get(row+1).size())
            downNext = helper(row+1, col+1, n, tri);
        
        return tri.get(row).get(col) + Math.min(down, downNext);
    }

    private int memoization(int row, int col, int n, List<List<Integer>> tri, List<List<Integer>> dp) {
        if(row == n-1 && col >= 0 && col < tri.get(row).size())
            return tri.get(row).get(col);

        if(dp.get(row).get(col) != -1)
            return dp.get(row).get(col);
        
        int down = Integer.MAX_VALUE;
        int downNext = Integer.MAX_VALUE;
        if(row + 1 < n)
            down = memoization(row+1, col, n, tri, dp);
        if(row + 1 < n && col + 1 < tri.get(row+1).size())
            downNext = memoization(row+1, col+1, n, tri, dp);
        
        int ans = tri.get(row).get(col) + Math.min(down, downNext);
        dp.get(row).set(col, ans);
        return ans;
    }

    private int tabulation(int n, List<List<Integer>> tri, List<List<Integer>> dp) {
        for(int j=0; j<n; j++) {
            dp.get(n-1).set(j, tri.get(n-1).get(j));
        }

        for(int i=n-2; i>=0; i--) {
            for(int j=i; j>=0; j--) {
                
                int down = dp.get(i+1).get(j);
                int downNext = dp.get(i+1).get(j+1);
                
                int ans = tri.get(i).get(j) + Math.min(down, downNext);
                dp.get(i).set(j, ans);
            }
        }

        return dp.get(0).get(0);
    }

    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        // return helper(0, 0, n, triangle);
        List<List<Integer>> dp = new ArrayList<>();
        // for(int i=0; i<n; i++) {
        //     dp.add(new ArrayList<>(Collections.nCopies(triangle.get(i).size(), -1)));
        // }
        for(int i=0; i<n; i++) {
            dp.add(new ArrayList<>(Collections.nCopies(triangle.get(i).size(), 0)));
        }
        

        // return memoization(0, 0, n, triangle, dp);
        return tabulation(n, triangle, dp);
    }
}