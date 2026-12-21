class Solution {
    public void nextPermutation(int[] nums) {
        int n=nums.length;
        int ind=-1;
        for(int i=n-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                ind=i;
                break;
            }
        }
        if(ind==-1){
            Arrays.sort(nums);
        }
        else {
            int min=101;
            int swap=-1;
            for(int i=n-1;i>ind;i--){
                if(nums[i]>nums[ind] && nums[i]<min){
                    min=nums[i];
                    swap=i;
                }
            }
            int temp=nums[ind];
            nums[ind]=nums[swap];
            nums[swap]=temp;
            Arrays.sort(nums,ind+1,n);
        }
    }
}