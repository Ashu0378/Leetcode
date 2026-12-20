class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> list=new ArrayList<>();
        int n=nums.length;
        int num1=0;
        int count1=0;
        int num2=0;
        int count2=0;
        for(int num:nums){
            if(num==num1) count1++;
            else if(num==num2) count2++;
            else if(count1==0){
                num1=num;
                count1=1;
            }
            else if(count2==0){
                num2=num;
                count2=1;
            }
            else{
                count1--;
                count2--;
            }
        }
        int freq1=0;
        int freq2=0;
        for(int num:nums){
            if(num==num1) freq1++;
            if(num==num2) freq2++;
        }
        if(freq1 > n/3) list.add(num1);
        if(freq2 > n/3 && num1!=num2) list.add(num2);
        return list;
    }
}