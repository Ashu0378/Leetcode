class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long[] prefix=new long[n];
        long[] suffix=new long[n];
        long a=0;
        long b=0;

        for(int i=0;i<n;i++){
            a+=nums[i];
            b+=(nums[n-i-1]);
            prefix[i]=a;
            suffix[n-i-1]=b;
        }
        long min=Long.MAX_VALUE;
        int minIndex=0;

        long t1;
        long t2;
        for(int i=0;i<n;i++){
            t1=prefix[i]/(i+1);
            if(i!=n-1) t2=suffix[i+1]/(n-i-1);
            else t2=0;

            if(Math.abs(t1-t2)<min){
                minIndex=i;
                min=Math.abs(t1-t2);
            }
        }
        return minIndex;
    }
}