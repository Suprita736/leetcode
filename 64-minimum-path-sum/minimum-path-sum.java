class Solution {
    // public int min(int[][] grid, int m,int n,int[][] dp){
    //     if((m == grid.length && n != grid[0].length) || (m != grid.length && n == grid[0].length)) return Integer.MAX_VALUE;
    //     if(m == grid.length-1 && n == grid[0].length-1) return grid[grid.length-1][grid[0].length-1];
    //     if(dp[m][n] != -1) return dp[m][n];
    //     return dp[m][n] = grid[m][n] + Math.min(min(grid , m + 1, n, dp), min(grid, m , n+1, dp));
    // }
    public int minPathSum(int[][] grid) {
        int[][] dp = new int[grid.length][grid[0].length];
        // for(int i = 0;i < dp.length;i++){
        //     for(int j=0;j < dp[i].length;j++){
        //         dp[i][j] = -1;
        //     }
        // }
        for(int i = 0;i < dp.length;i++){
           for(int j=0;j < dp[i].length;j++){
            if(i == 0 && j == 0) dp[0][0] = grid[0][0];
            else if(i == 0 && j != 0) dp[i][j] = grid[i][j] + dp[i][j-1];
            else if(i != 0 && j == 0) dp[i][j] = grid[i][j] + dp[i-1][j];
            else dp[i][j] = grid[i][j] + Math.min(dp[i-1][j], dp[i][j-1]);
           }
        }
        return dp[grid.length-1][grid[0].length-1];
        // return min(grid, 0, 0, dp);
    }
}