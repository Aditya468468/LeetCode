class Solution {
    public String kthDistinct(String[] arr, int k) 
    {

        Set<String> unique=new HashSet<>();
        Set<String> set=new HashSet<>();

        int count=1;

        for(int i=0;i<arr.length;i++)
        {
            String s=arr[i];
            if(set.contains(s))
            {
                if(unique.contains(s))
                {
                    unique.remove(s);
                }
                
            }
            else
            {
                unique.add(s);
                count++;
                set.add(s);
            }

        }
        //now we have distict set

      
        int distinct=0;

        for(int i=0;i<arr.length;i++)
        {
            if(unique.contains(arr[i]))
            {
                distinct++;
            }
            if(distinct==k)
            {
                return arr[i];
            }
        }

        return "";

    }
}