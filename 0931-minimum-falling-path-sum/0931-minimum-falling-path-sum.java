class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n=matrix.length;
        int[][] dp=new int[n][n];
        for(int[] row:dp){
            Arrays.fill(row,Integer.MAX_VALUE);
        }
        int ans=Integer.MAX_VALUE;
        for(int i=0;i<matrix[0].length;i++){
            ans=Math.min(ans,helper(matrix,dp,0,i));
        }
        return ans;
    }
    public int helper(int[][] matrix,int[][] dp,int row,int col){
        if(col>=matrix.length || col<0) return Integer.MAX_VALUE;
        if(row==matrix.length-1) return matrix[row][col];
        
        if(dp[row][col]!=Integer.MAX_VALUE) return dp[row][col];

        int down=helper(matrix,dp,row+1,col);
        int d_left=helper(matrix,dp,row+1,col-1);
        int d_right=helper(matrix,dp,row+1,col+1);
        
        return dp[row][col]=matrix[row][col]+Math.min(down,Math.min(d_left,d_right));
    }
}