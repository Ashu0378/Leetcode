class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans=new ArrayList<>();
        Set<List<Integer>> unique=new HashSet<>();
        for(int i=0;i<nums.length-1;i++){
            Set<Integer> set=new HashSet<>();
            for(int j=i+1;j<nums.length;j++){
                int num= -(nums[i]+nums[j]);
                if(set.contains(num)){
                    List<Integer> list=new ArrayList<>();
                    list.add(nums[i]);
                    list.add(num);
                    list.add(nums[j]);
                    if(!unique.contains(list)){
                        unique.add(list);
                        ans.add(list);
                    }
                }
                set.add(nums[j]);
            }
        }
        return ans;
    }
}