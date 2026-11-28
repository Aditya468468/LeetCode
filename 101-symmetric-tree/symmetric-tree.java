/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int val) { data = val; left = null, right = null }
 * }
 **/

class Solution 
{
    public boolean check(TreeNode left,TreeNode right)
    {
        //Means at both sides we dont have node
        if(right==null && left==null) return true;
        //Means one of the node is null other isnt--> false
        if(right==null || left==null) return false;
        //Lets check value
        if(right.val!=left.val) return false;
        //Now we propagate the check to next nodes
        return check(left.left,right.right) && check(left.right,right.left);

    }
    public boolean isSymmetric(TreeNode root) 
    {
        if(root==null) return true;

        return check(root.left,root.right);
        
       
    }
}