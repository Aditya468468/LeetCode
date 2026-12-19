class Solution {
    public boolean isPrefixString(String s, String[] words) 
    {
        int n=s.length();
        int k=0;
        for(int i=0;i<words.length;i++)
        {
            String st=words[i];

            for(int j=0;j<st.length();j++)
            {
                if(k==s.length())
                {
                    return false; //we have reach the end, but word is still running, Sooo Not possible.
                } 
                if(st.charAt(j)!=s.charAt(k))
                {
                    return false;
                }
                k++;
            }
            if(k==s.length()) return true; // we matched and new word has not started yet
        }


        return k==s.length();
        
    }
}