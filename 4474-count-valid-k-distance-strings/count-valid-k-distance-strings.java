class Solution 
{
    private static final long MOD=1_000_000_007L;

    public long pow(long x,long y)
    {
        if(y==0) return 1L;

        if(y==1) 
        {
            return x%MOD;
        }

        if(y%2==0)
        {
            return pow((x*x)%MOD,y/2)%MOD;
        }
        else
        {
            return (x*pow(x,y-1))%MOD;
        }
    }
    public int countValidStrings(int n, int k) 
    {
        //I just used Hint--> could not understand much !!
        long first=pow(26L,k);
        long second=pow(25L,n-k);
        return (int)((first*second)%MOD);
        
    }
}