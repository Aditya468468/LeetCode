class Solution {
    public int findCenter(int[][] edges) 
    {
        //The center will be the node--> which is connected to all the other nodes.
        
        int totalNodes=edges.length+1;
        Map<Integer,List<Integer>> adj=new HashMap<>();

        for(int[]e:edges)
        {
            int u=e[0];
            int v=e[1];

            if(!adj.containsKey(u))
            {
                adj.put(u,new ArrayList<>());
            }

            if(!adj.containsKey(v))
            {
                adj.put(v,new ArrayList<>());
            }
            //adding bi-directional
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        for (Map.Entry<Integer,List<Integer>> entry:adj.entrySet()) 
        {
            if (entry.getValue().size()==totalNodes-1) 
            {
                return entry.getKey();
            }
        }

        return -1;

        
    }
}