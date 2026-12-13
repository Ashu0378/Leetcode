class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        boolean flag=true;
        for(int i=0;i<s.length();i++){
            if(flag){
                flag=false;
                sb.append(s.charAt(i));
            }
            else{
                flag=true;
                sb.append((char)(s.charAt(i-1)+(int)s.charAt(i)-'0'));
            }
        }
        return sb.toString();
    }
}