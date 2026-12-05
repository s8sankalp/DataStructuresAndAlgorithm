class Solution {
    public String resultingString(String s) {
        Stack<Character> st=new Stack<>();
        for(char c:s.toCharArray())
        {
            if(!st.isEmpty()&&(Math.abs((int)(st.peek()-c))==1||Math.abs((int)(st.peek()-c))==25))
            {
                st.pop();
            }
            else{
                st.push(c);
            }
        }
        StringBuilder str=new StringBuilder();
        while(!st.isEmpty())
        {
            str.append(st.pop());
        }
        return str.reverse().toString();
    }
}