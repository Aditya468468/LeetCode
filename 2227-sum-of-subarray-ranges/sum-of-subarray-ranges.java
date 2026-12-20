class Solution 
{
    public long sumOfMaximums(int[] nums)
    {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int []ngE=new int[n];
        int []pgEE=new int[n];

        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && nums[st.peek()]<nums[i])
            {
                ngE[st.pop()]=i;
            }
            st.push(i);
        }

        while(!st.isEmpty())
        {
            ngE[st.pop()]=n;
        }

        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() && nums[st.peek()]<=nums[i])
            {
                pgEE[st.pop()]=i;
            }
            st.push(i);
        }

        while(!st.isEmpty())
        {
            pgEE[st.pop()]=-1;
        }

        long sum=0;
        for(int i=0;i<n;i++)
        {
            int left=i-pgEE[i];
            int right=ngE[i]-i;
            sum+=(1L*nums[i]*right*left);
        }

        return sum;

    }

    public long sumOfMinimums(int[] nums)
    {
        int n=nums.length;
        Stack<Integer> st=new Stack<>();
        int []nsE=new int[n];
        int []psEE=new int[n];

        for(int i=0;i<n;i++)
        {
            while(!st.isEmpty() && nums[st.peek()]>nums[i])
            {
                nsE[st.pop()]=i;
            }
            st.push(i);
        }

        while(!st.isEmpty())
        {
            nsE[st.pop()]=n;
        }

        for(int i=n-1;i>=0;i--)
        {
            while(!st.isEmpty() && nums[st.peek()]>=nums[i])
            {
                psEE[st.pop()]=i;
            }
            st.push(i);
        }

        while(!st.isEmpty())
        {
            psEE[st.pop()]=-1;
        }

        long sum=0;
        for(int i=0;i<n;i++)
        {
            int left=i-psEE[i];
            int right=nsE[i]-i;
            sum+=(1L*nums[i]*right*left);
        }

        return sum;

    }
    public long subArrayRanges(int[] nums) 
    {

        return sumOfMaximums(nums)-sumOfMinimums(nums);
        
    }
}