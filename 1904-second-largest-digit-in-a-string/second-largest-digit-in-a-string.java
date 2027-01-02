class Solution 
{
    public int secondHighest(String s) 
    {
        List<Integer> nums=new ArrayList<>();

        for(int i=0;i<s.length();i++)
        {
            char ch=s.charAt(i);

            if(Character.isDigit(ch))
            {
                int x=ch-'0';
                nums.add(x);
            }
            
        }


        // StringBuilder st=new StringBuilder();

        // for(int i=0;i<s.length();i++)
        // {
        //     char ch=s.charAt(i);

        //     if(Character.isDigit(ch))
        //     {
        //         st.append(ch);
        //     }
        //     else
        //     {
        //         if(!st.isEmpty())
        //         {
        //             nums.add(st.toString());
        //             st.setLength(0);
        //         }
        //     }
        // }

        System.out.print(nums);

        int max=-1;
        int smax=-1;

        for(int i=0;i<nums.size();i++)
        {
            int num=nums.get(i);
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