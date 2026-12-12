class Solution {
    public long maxProduct(int[] nums) 
    {
        //Sorting should work--> We need to See the extremes tho

        Arrays.sort(nums);

        int i=0;
        int j=nums.length-1;
        long ans=1;
        int cnt=0;

        while(i<j && cnt<2)
        {
            int x=Math.abs(nums[j]);
            int y=Math.abs(nums[i]);

            if(x>y)
            {
                ans*=x;
                j--;
            }
            else
            {
                ans*=y;
                i++;
            }
            cnt++;
        }
        //So we have 2 max with us;
        ans*=(100000);
        //See we can have 3 elements so can always make it positive by making one replacement
        // - * - = + --> choose +
        // - * + = - --> choose -
        // + * + = + --> choose +
        
        //But see --> There can be option of overflow ?? --> Nope--> We using LONG 
        return (long)Math.abs(ans);


        
    }
}