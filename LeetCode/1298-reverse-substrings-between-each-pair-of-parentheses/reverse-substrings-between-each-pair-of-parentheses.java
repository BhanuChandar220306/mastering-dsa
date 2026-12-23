class Solution {
    public String reverseParentheses(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch!=')')
            {
                st.push(ch);
            }else{
                StringBuilder temp=new StringBuilder();
                while(st.peek()!='(')
                {
                    temp.append(st.pop());
                }
                st.pop();
                for(int j=0;j<temp.length();j++)
                {
                    st.push(temp.charAt(j));
                }
            }
        }
        StringBuilder result=new StringBuilder();
        for(char ch:st)
        {
            result.append(ch);
        }
        return result.toString();
    }
}