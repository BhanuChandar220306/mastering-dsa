class Solution {
    public String finalString(String s) {
        Deque<Character> dq=new ArrayDeque<>();
        boolean reversed=false;
        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);
            if(ch=='i')
            {
                reversed=!reversed;
            }else if(reversed){
                dq.offerFirst(ch);
            }else{
                dq.offerLast(ch);
            }
        }
        StringBuilder st=new StringBuilder();
        if(reversed){
            while(!dq.isEmpty())
            {
                st.append(dq.pollLast());
            }
        }else{
            while(!dq.isEmpty())
            {
                st.append(dq.pollFirst());
            }
        }
        return st.toString();
    }
}