class Solution {
    public long findPermutationDifference(String s, String t) 
    {
        Map<Character,List<Integer>> sMap= new HashMap<>();
        Map<Character,List<Integer>> tMap= new HashMap<>();

        for(int i=0;i<s.length();i++)
        {
            char sx=s.charAt(i);
            char tx=t.charAt(i);

            if(!sMap.containsKey(sx))
            {
                sMap.put(sx,new ArrayList<>());
            }
            sMap.get(sx).add(i);

            if(!tMap.containsKey(tx))
            {
                tMap.put(tx,new ArrayList<>());
            }
            tMap.get(tx).add(i);
        }

        long ans=0;

        for(Map.Entry<Character,List<Integer>> it:sMap.entrySet())
        {
            char ch=it.getKey();

            List<Integer> listS=sMap.get(ch);
            List<Integer> listT=tMap.get(ch);

            for(int i=0;i<listS.size();i++)
            {
                ans+=Math.abs(listS.get(i)-listT.get(i));
            }
        }

        return ans;
        
    }
}