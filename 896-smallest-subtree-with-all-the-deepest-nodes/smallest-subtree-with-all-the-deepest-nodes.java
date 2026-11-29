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

    public int depthOfTree(TreeNode node)
    {
        if(node==null) return 0;

        return 1+Math.max(depthOfTree(node.left),depthOfTree(node.right));
    }
    public TreeNode find(TreeNode node, int depth,int maxDepth)
    {
        if(node==null) return null;
        if(node.left==null && node.right==null)
        {
            if(depth==maxDepth)
            {
                return node;
            }
        }
        TreeNode left=find(node.left,depth+1,maxDepth);
        TreeNode right=find(node.right,depth+1,maxDepth);

        if(left!=null && right!=null)
        {
            return node;
        }
        else if(left==null) return right;
        else return left;
        
    }
    public TreeNode subtreeWithAllDeepest(TreeNode root) 
    {

        int maxDepth=depthOfTree(root);

        return find(root,1,maxDepth);
        
    }
}