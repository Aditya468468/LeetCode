class Solution {
    public int minLights(int[] lights) 
    {
        //Lets seperate the illuminated ranges
        int n=lights.length;
        List<int[]> illuminate=new ArrayList<>();

        for(int i=0;i<n;i++)
        {
            int v=lights[i];
            if(v!=0)
            {
                int left=Math.max(0,i-v);
                int right=Math.min(i+v,n-1);
                illuminate.add(new int[]{left,right});
            }

        }

        Collections.sort(illuminate,(a,b)->Integer.compare(a[0], b[0]));


        //Now we have a array having glow-range,
        //Lets merge them
        List<int[]> merged = new ArrayList<>();

        for(int i=0;i<illuminate.size();i++)
        {
            if(merged.isEmpty() || merged.get(merged.size()-1)[1]<illuminate.get(i)[0])
            {
                merged.add(illuminate.get(i)); //Non overlap
            }
            else
            {
                // Overlap found, update the end boundary of the last interval
                merged.get(merged.size()-1)[1] = Math.max(merged.get(merged.size() - 1)[1], illuminate.get(i)[1]);
            }
        }

        //Now we have a range of illuminated 

        int addCnt=0;
        int next=0;
        for(int[]interval:merged)
        {
            if(interval[0]>next)
            {
                int len=interval[0]-next;
                addCnt+=(len+2)/3;
            }
            next=interval[1]+1;
        }
        if (next<n) {
            int len=n-next;
            addCnt+=(len+2)/3;
        }

        return addCnt;


        
    }
}