class Solution 
{
    public int secondHighest(String s) 
    {

        Set<Integer> nums=new HashSet<>();

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(Character.isDigit(ch))
            {
                int x=ch-'0';
                nums.add(x);
            }
            
        }


        int max=-1;
        int smax=-1;

        for(int num:nums)
        {
            if(num>max)
            {
                smax=max;
                max=num;
            }
            else if(num>smax && num!=max)
            {
                smax=num;
            }
        }

        return smax;
        
    }
}