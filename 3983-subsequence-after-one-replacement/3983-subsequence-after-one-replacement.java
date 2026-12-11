class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int[] prefix=new int[s.length()];
        int[] suffix=new int[s.length()];
        Arrays.fill(prefix,-1);
        Arrays.fill(suffix,-1);
        int i=0;
        int j=0;
        while(i<s.length() && j<t.length()){
            if(s.charAt(i)==t.charAt(j)){
                prefix[i]=j;
                i++;
            }
            j++;
        }
        if(i==s.length()) return true;
        i=s.length()-1;
        j=t.length()-1;
        while(i>=0 && j>=0){
            if(s.charAt(i)==t.charAt(j)){
                suffix[i]=j;
                i--;
            }
            j--;
        }

        for(int k=0;k<s.length();k++){
            int leftBound=(k==0)? -1:prefix[k - 1];
            int rightBound=(k==s.length()-1)?t.length():suffix[k + 1];

            boolean canMatchPrefix=(k==0)||(leftBound!=-1);
            boolean canMatchSuffix=(k==s.length()-1)||(rightBound!=-1);

            if (canMatchPrefix && canMatchSuffix && rightBound-leftBound>=2){
                return true;
            }
        }
        return false;
    }
}