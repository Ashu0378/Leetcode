class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] next=new int[n];
        next[n-1]=0;
        int max=height[n-1];
        for(int i=n-2;i>=0;i--){
            next[i]=max;
            if(max<=height[i]){
                max=height[i];
            }
        }
        int[] prev=new int[n];
        prev[0]=0;
        max=height[0];
        for(int i=1;i<n;i++){
            prev[i]=max;
            if(max<=height[i]){
                max=height[i];
            }
        }

        int ans=0;

        for(int i=1;i<n-1;i++){
            if(next[i]<=height[i] || prev[i]<=height[i]) continue;
            int min=Math.min(next[i],prev[i]);
            ans+=(min-height[i]);
        }
        return ans;
    }
}