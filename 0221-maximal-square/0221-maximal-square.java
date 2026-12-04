class Solution {
    //int max;
    public int maximalSquare(char[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;

        int[][] dp=new int[m][n];
        for(int[] row:dp){
            Arrays.fill(row,-1);
        }
        int max = 0;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                max = Math.max(max, helper(matrix, dp, i, j));
            }
        }
        return max * max;
    }
    public int helper(char[][] grid,int[][] dp,int row,int col){
        if(row >= grid.length || col>=grid[0].length){
            return 0;
        }
        if(dp[row][col]!=-1) return dp[row][col];

        int right=helper(grid,dp,row,col+1);
        int diag=helper(grid,dp,row+1,col+1);
        int down=helper(grid,dp,row+1,col);

        if(grid[row][col]=='1'){
            return dp[row][col]=1+Math.min(right,Math.min(down,diag));
        }
        else{
            return dp[row][col]=0;
        }

        
    }
}