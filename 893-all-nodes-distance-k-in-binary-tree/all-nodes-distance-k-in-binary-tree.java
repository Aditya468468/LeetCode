/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution 
{
    public void find(TreeNode node,Map<TreeNode,TreeNode> map,Set<TreeNode> set,int k,int curr,List<Integer> ans)
    {
        if(node==null || set.contains(node))
        {
            return;
        }
        //add to set
        set.add(node);
        //Do we later need to remove ?? Umm dont think soo as we arent backtracking to explore all paths, One phase should be fine!!

        if(curr==k)
        {
            ans.add(node.val);
            return;
        }

        TreeNode parent=map.get(node);

        find(node.left,map,set,k,curr+1,ans);
        find(node.right,map,set,k,curr+1,ans);
        find(parent,map,set,k,curr+1,ans);

    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) 
    {
        Map<TreeNode,TreeNode> map = new HashMap<>();
        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty())
        {
            int size=q.size();
            for(int i=0;i<size;i++)
            {
                TreeNode node=q.poll();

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
        //Now we have Node with there parent Mapping
        //Now we can Move 3 ways left,right and Up
        List<Integer> ans=new ArrayList<>();

        find(target,map,new HashSet<>(),k,0,ans);

        return ans;
    }
}