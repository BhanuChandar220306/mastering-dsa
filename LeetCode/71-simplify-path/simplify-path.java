class Solution {
    public String simplifyPath(String path) {
        Stack<String> st=new Stack<>();

        String[] parts=path.split("/");
        for(String str:parts)
        {
            if(str.equals("")||str.equals("."))
            {
                continue;
            }
            else if(str.equals(".."))
            {
                if(!st.isEmpty())
                {
                    st.pop();
                }
            }else{
                st.push(str);
            }
        }
        StringBuilder sb=new StringBuilder();

        for(String dir:st)
        {
            sb.append("/");
            sb.append(dir);
        }
        if(sb.length()==0)
        {
            return "/";
        }
        return sb.toString();
    }
}