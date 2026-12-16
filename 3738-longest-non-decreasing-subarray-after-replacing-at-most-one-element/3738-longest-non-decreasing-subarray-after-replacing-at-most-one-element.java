class Solution {
    public int longestSubarray(int[] nums) {
        int n=nums.length;
        int prev=0;
        int i=0;
        int ans=1;
        while(i<n){
            int j=i;
            while(j+1<n && nums[j]<=nums[j+1]){
                j++;
            }
            int len=j-i+1;

            ans=Math.max(ans,Math.min(len+1,n));

            if(i>=2){
                boolean changeLeft=(nums[i-2]<=nums[i]);
                boolean changeRight=(i+1<n) && (nums[i-1] <=nums[i+1]);

                if(changeLeft || changeRight){
                    ans=Math.max(ans,prev+len);
                }
            }
            prev=len;
            i=j+1;
        }
        return ans;
    }
}