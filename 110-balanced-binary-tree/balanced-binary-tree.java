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
    public boolean isBalanced(TreeNode root) {
        if(aa(root)==-1){
            return false;
        }
        return true;
    }
    public int aa(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftheight=aa(root.left);
        if(leftheight==-1){
            return -1;
        }
        int rightheight=aa(root.right);
        if(rightheight==-1){
            return -1;
        }

        if(Math.abs(leftheight-rightheight)>1){
            return -1;
        }
        else{
            return Math.max(leftheight,rightheight)+1;
        }
    }
}