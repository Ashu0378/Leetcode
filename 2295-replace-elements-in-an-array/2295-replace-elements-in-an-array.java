class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // ArrayList<Integer> list=new ArrayList<>();

        // for(int num:nums){
        //     list.add(num);
        // }

        // for(int i=0;i<operations.length;i++){
        //     int index=list.indexOf(operations[i][0]);
        //     list.set(index,operations[i][1]);
        // }
        // for(int i=0;i<nums.length;i++){
        //     nums[i]=list.get(i);
        // }
        // return nums;

        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] op:operations){
            int old=op[0];
            int newV=op[1];
            int idx=map.get(old);

            nums[idx]=newV;
            map.remove(old);
            map.put(newV,idx);

        }
        return nums;
        
    }
}