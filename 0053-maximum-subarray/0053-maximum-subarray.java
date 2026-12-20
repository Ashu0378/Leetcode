class Solution {
    public int maxSubArray(int[] nums) {
        int currSum=0;
        int bestSum=Integer.MIN_VALUE;
        for(int num:nums){
            currSum=Math.max(num,currSum+num);
            bestSum=Math.max(bestSum,currSum);
        }
        return bestSum;
    }
}