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
class Solution 
{
    int maxInf=0;

    public void infectThemAll(TreeNode node,int time,Map<TreeNode,TreeNode> map,Set<TreeNode> visited)
    {

        if(node==null || visited.contains(node)) return; // End point or Already visited

        maxInf=Math.max(maxInf,time);

        visited.add(node); //Now we visited

        TreeNode parent=map.get(node);

        //Lets Move
        infectThemAll(node.left,time+1,map,visited);
        infectThemAll(node.right,time+1,map,visited);
        infectThemAll(parent,time+1,map,visited);

    }
    public int amountOfTime(TreeNode root, int start) 
    {
        //
        Map<TreeNode,TreeNode> map=new HashMap<>();
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        TreeNode startNode=null; // We gonna Find you 
        while(!q.isEmpty())
        {
            int size=q.size();
            for(int i=0;i<size;i++)
            {
                TreeNode node=q.poll();
                if(node.val==start)
                {
                    startNode=node;
                }
                if(node.left!=null)
                {
                    map.put(node.left,node);
                    q.offer(node.left);
                }
                if(node.right!=null)
                {
                    map.put(node.right,node);
                    q.offer(node.right);
                }
            }
        }

        infectThemAll(startNode,0,map,new HashSet<>());

        return maxInf;       
    }
}