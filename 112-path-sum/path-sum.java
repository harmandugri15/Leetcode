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
class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null){
            return false;
        }
        return summ(root,0,targetSum);
    }
    public boolean summ(TreeNode root,int currsum,int targetSum){
        if(root==null){
            return false;
        }
        currsum+=root.val;
        if(root.left==null && root.right==null){
            if(currsum==targetSum){
                return true;
            }
        }
        return summ(root.left,currsum,targetSum) || summ(root.right,currsum,targetSum);
    }
}