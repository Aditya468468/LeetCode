class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) 
    {
        Map<Integer,Boolean> map=new HashMap<>();

        for(int i=0;i<bulbs.size();i++)
        {
            int bulbId=bulbs.get(i);

            if(!map.containsKey(bulbId))
            {
                map.put(bulbId,true); // new bulb wil be switched off
            }
            else
            {
                if(map.get(bulbId))
                {
                    map.put(bulbId,false);
                }
                else
                {
                    map.put(bulbId,true);
                }
            }
        }

        List<Integer> ans=new ArrayList<>();
        
        for(Map.Entry<Integer,Boolean> it:map.entrySet())
        {
            int bulb=it.getKey();
            boolean state=it.getValue();

            if(state)
            {
                ans.add(bulb);
            }
        }

        Collections.sort(ans);

        return ans;
        
    }
}