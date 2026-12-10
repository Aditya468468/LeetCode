class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) 
    {
        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],i);
        }

        for(int i=0;i<operations.length;i++)
        {
            int x=operations[i][0];
            if(map.containsKey(x))
            {
                int xIdx=map.get(x);
                nums[xIdx]=operations[i][1];
                map.remove(x); 
                map.put(operations[i][1],xIdx); //Later it can also be replaced 
            }
        }

        return nums;

        
    }
}