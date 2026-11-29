class Solution 
{
    public int reverse(int num)
    {
        int rev=0;
        while(num!=0)
        {
            int ld=num%10;
            rev=(rev*10)+ld;
            num/=10;
        }

        return rev;
    }
    public int findMirrorException(int[] nums) 
    {
        Set<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++)
        {
            set.add(nums[i]);
        }

        int ans=-1;

        for(int x:set)
        {
            int rev=reverse(x);
            if(!set.contains(rev))
            {
                return x;
            }
        }

        return -1;

    }
}