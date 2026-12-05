class Solution {
    public String resultingString(String s) 
    {
        Stack<Character> st=new Stack<>();
        if(s.length()<2) return s;
        
        for(int i=0;i<s.length();i++)
        {
            if(st.isEmpty())
            {
                st.push(s.charAt(i));
            }
            else
            {
                char ch=st.peek();
                if(Math.abs(ch-s.charAt(i))==1 || Math.abs(ch-s.charAt(i))==25)
                {
                    st.pop();
                }
                else
                {
                    st.push(s.charAt(i));
                }
            }
        }

        StringBuilder ans=new StringBuilder();

        while(!st.isEmpty())
        {
            ans.append(st.pop());
        }

        return ans.reverse().toString();

        

        
    }
}