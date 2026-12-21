class Solution {
    public String decodeString(String s) {
      Stack<Integer> countStack=new Stack<>();
      Stack<StringBuilder> stringStack=new Stack<>();

      StringBuilder current=new StringBuilder();
      
      int number=0;

      for(int i=0;i<s.length();i++)
      {
        char ch=s.charAt(i);

        if(Character.isDigit(ch))
        {
            number=number*10+(ch-'0');
        }
        else if(ch=='[')
        {
            countStack.push(number);
            stringStack.push(current);
            number=0;
            current=new StringBuilder();
        }
        else if(ch==']')
        {
            int count=countStack.pop();
            StringBuilder previous=stringStack.pop();
            for(int j=0;j<count;j++)
            {
                previous.append(current);
            }
            current=previous;
        }else{
            current.append(ch);
        }
      }
      return current.toString();
    }
}