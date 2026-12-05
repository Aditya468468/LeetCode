class Solution {
    public String resultingString(String s) 
    {
        StringBuilder str=new StringBuilder(s);
        int i=0;

        String ans="";
        while(str.length()>=2 && i<str.length()-1)
        {
            int diff=Math.abs(str.charAt(i)-str.charAt(i+1));
            if(diff==1 || diff==25)
            {
                str.deleteCharAt(i);
                str.deleteCharAt(i);
                if(i>0) //Step back one step
                {
                    i--;
                }
            }
            else
            {
                i++;
            }
        }

        return str.toString();
        
    }
}