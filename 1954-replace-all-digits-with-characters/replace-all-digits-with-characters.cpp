class Solution 
{
public:
    void shift(string& str,int idx,char c,int x)
    {
        char replace=(char)(c+x);
        str[idx]=replace;
    }
    string replaceDigits(string s) 
    {

        for(int i=1;i<s.length();i+=2)
        {
            char c=s[i-1];
            int x=(s[i]-'0');
            shift(s,i,c,x);
        }

        return s;
        
    }
};