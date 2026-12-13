class Solution 
{
    public void shift(StringBuilder str,int idx,char c,int x)
    {
        char replace=(char)(c+x);
        str.setCharAt(idx,replace);
    }
    public String replaceDigits(String s) 
    {
        StringBuilder str=new StringBuilder(s);

        for(int i=1;i<str.length();i+=2)
        {
            char c=str.charAt(i-1);
            int x=(str.charAt(i)-'0');
            shift(str,i,c,x);
        }

        return str.toString();
        
    }
}