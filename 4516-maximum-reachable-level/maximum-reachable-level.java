class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) 
    {

        int level=x;
        while(true)
        {
            if(t==0) break;
            if(level>=100) return 100;
            if(level<70)
            {
                if(t-fastRate<0)
                {
                    break;
                }
                t-=fastRate;
                level++;

            }
            else if(level>=70)
            {
                if(t-slowRate<0)
                {
                    break;
                }
                t-=slowRate;
                level++;
            }

        }

        return level;
        
    }
}