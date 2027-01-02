class Solution {
    public int secondHighest(String s) {
        int lar=-1;
        int lar2=-1;
        for(char ch:s.toCharArray()){
            if(ch>='0' && ch<='9'){
                int num=ch-'0';
                if(lar<num){
                    lar2=lar;
                    lar=num;
                }
                if(lar>num && lar2<num){
                    lar2=num;
                }
            }
        }
        return lar2;
    }
}