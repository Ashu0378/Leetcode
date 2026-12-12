class Solution {
    public long maxProduct(int[] nums) {
        long max=Long.MIN_VALUE;
        long max2=Long.MIN_VALUE;

        for(int num:nums){
            long val=Math.abs((long)num);
            if(val>max){
                max2=max;
                max=val;
            }
            else if(val > max2){
                max2=val;
            }
        }
        return max2*max*100000L;
    

    }
}