/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int data;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/


class Pair
{
    TreeNode node;
    int x;
    int y;

    public Pair(TreeNode node,int x,int y)
    {
        this.node=node;
        this.x=x;
        this.y=y;
    }
}
class Solution 
{
    public List<List<Integer>> verticalTraversal(TreeNode root) 
    {
        //Lets do the traversal then we will see
        List<List<Integer>> ans=new ArrayList<>();
        if(root==null) return ans;
        Queue<Pair> q=new LinkedList<>();
        q.offer(new Pair(root,0,0));
       
        Map<Integer,List<Pair>> map=new TreeMap<>();

        while(!q.isEmpty())
        {
            int size=q.size();
        
            for(int i=0;i<size;i++)
            {
                Pair p=q.poll();
                TreeNode node=p.node;
                int x=p.x;
                int y=p.y;
                //Adding these in map.
                if(!map.containsKey(y))
                {
                    map.put(y,new ArrayList<>());
                }
                map.get(y).add(p);

                if(node.left!=null)
                {
                    q.offer(new Pair(node.left,x+1,y-1));
                }
                if(node.right!=null)
                {
                    q.offer(new Pair(node.right,x+1,y+1));
                }
            }
        }

        //As TreeMap is there, The col ordering is intact
        for(Map.Entry<Integer,List<Pair>> it:map.entrySet())
        {
            int col=it.getKey();
            List<Pair> list=it.getValue();
            Collections.sort(list,(a,b)->
            {
                if(a.x == b.x)
                {
                    return a.node.val - b.node.val;
                }
                return a.x-b.x;
            });
            
            List<Integer> temp=new ArrayList<>();
            for(int i=0;i<list.size();i++)
            {
                temp.add(list.get(i).node.val);
            }
            ans.add(temp);

        }

        return ans;
        
    }   
}