class Solution {
    public long maxProduct(int[] nums) 
    {
        //See we can have 3 elements so can always make it positive by making one replacement
        // - * - = + --> choose +
        // - * + = - --> choose -
        // + * + = + --> choose +

        //If we consider all the values as +ve--> taking max and 2nd max will always give us the
        // Right ans

        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++)
        {
            int value=Math.abs(nums[i]);

            if(value>max)
            {
                smax=max;
                max=value;
            }
            else if(value>smax)
            {
                smax=value;
            }
        }

        return 100000L*max*smax;
        
    }
}