/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) 
    {
        ///// T T T T T F F F F
        // Well thats when we apply BS on ans, when we have a monotonic boundaries
        int low=1;
        int high=n;
        int ans=n;
        while(low<=high)
        {
            int mid=low+(high-low)/2;

            if(isBadVersion(mid)) //means its bad
            {
                ans=mid; // this can be First bad version 
                high=mid-1; //Because all the versions after it is also BAD.
            }
            else
            {
                //Before it all will be good 
                low=mid+1;
            }

        }

        return ans;
        
    }
}