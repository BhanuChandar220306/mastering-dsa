class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s=new Stack<>();
        for(String str:tokens)
        {
            if(str.equals("+")|| str.equals("-")|| str.equals("*")||str.equals("/"))
            {
                int b=s.pop();
                int a=s.pop();

                int result=0;

                switch(str)
                {
                    case"+":
                    result=a+b;
                    break;
                    case"-":
                    result=a-b;
                    break;
                    case"*":
                    result=a*b;
                    break;
                    case"/":
                    result=a/b;
                    break;
                }
                s.push(result);
            }else{
                s.push(Integer.parseInt(str));
            }
        }
        return s.pop();
    }
}