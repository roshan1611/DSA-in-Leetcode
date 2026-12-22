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
    List<Integer> arr=new ArrayList<>();
    public void flatten(TreeNode root) 
    {
        preorder(root);
        // Collections.sort(arr);
        TreeNode cur=root;
        // i=1 because root is first node
        for(int i=1;i<arr.size();i++)
        {
            TreeNode node=new TreeNode(arr.get(i));
            cur.right=node;
            cur.left=null;
            cur=node;
        }

    }
    public void preorder(TreeNode root)
    {
        if(root==null)
        {
            return;
        }
        arr.add(root.val);
        preorder(root.left);
        preorder(root.right);
    }
    
}