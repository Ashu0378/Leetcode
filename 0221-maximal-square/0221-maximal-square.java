class Solution {
    public int maximalSquare(char[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        int[][] dp=new int[m][n];

        int max=0;
        for(int i=0;i<n;i++){
            if(matrix[0][i]=='0'){
                dp[0][i]=0;
            }
            else{
                dp[0][i]=1;
                max=1;
            }
        }
        for(int i=0;i<m;i++){
            if(matrix[i][0]=='0'){
                dp[i][0]=0;
            }
            else{
                dp[i][0]=1;
                max=1;
            }
        }
        for(int i=1;i<m;i++){
            for(int j=1;j<n;j++){
                int top=dp[i-1][j];
                int left=dp[i][j-1];
                int topLeft=dp[i-1][j-1];
                if(matrix[i][j]=='1'){
                    dp[i][j]=Math.min(top,Math.min(left,topLeft))+1;
                    max=Math.max(max,dp[i][j]);
                }
            }
        }
        return max*max;
    }
}