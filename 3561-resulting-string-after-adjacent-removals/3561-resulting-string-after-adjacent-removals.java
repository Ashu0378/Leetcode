class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(char ch:s.toCharArray()){
            if(st.isEmpty()) st.push(ch);
            else{
                int temp=ch;
                int top=st.peek();
                if(temp+1==top || temp-1==top || (temp=='a' && top=='z') || (temp=='z' && top=='a')){
                    st.pop();
                }
                else{
                    st.push((char)temp);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}