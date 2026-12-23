class Solution {
    public long appealSum(String s) {
        int[] last=new int[26];
        Arrays.fill(last,-1);
        long ans=0;
        int n=s.length();
        for(int i=0;i<n;i++){
            int ind=s.charAt(i)-'a';
            long temp=(long)(i-last[ind])*(n-i);
            last[ind]=i;
            ans+=temp;
        }
        return ans;
    }
}