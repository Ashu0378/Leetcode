class Solution {
    public int[][] onesMinusZeros(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int[] onesRow=new int[m];
        int[] zerosRow=new int[m];
        int[] onesCol=new int[n];
        int[] zerosCol=new int[n];

        
        for(int i=0;i<m;i++){
            int ones=0;
            int zeros=0;
            for(int j=0;j<n;j++){
                if(grid[i][j]==1) ones++;
                else zeros++;
            }
            onesRow[i]=ones;
            zerosRow[i]=zeros;
        }
        for(int j=0;j<n;j++){
            int ones=0;
            int zeros=0;
            for(int i=0;i<m;i++){
                if(grid[i][j]==1) ones++;
                else zeros++;
            }
            onesCol[j]=ones;
            zerosCol[j]=zeros;
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                grid[i][j]=onesRow[i]-zerosRow[i]+onesCol[j]-zerosCol[j];
            }
        }
        return grid;
    }
}