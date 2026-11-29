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
    int mx=0;
    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return mx;
    }
    public void dfs(TreeNode root){
        if(root==null){
            return;
        }
        int left1=ok(root.left,root.val);
        int right1=ok(root.right,root.val);
        mx=Math.max(mx,left1+right1);
        dfs(root.left);
        dfs(root.right);
    }
    public int ok(TreeNode root,int value){
        if(root==null || root.val!=value){
            return 0;
        }
        int leftheight=ok(root.left,value);
        int rightheight=ok(root.right,value);
        return 1+Math.max(leftheight,rightheight);
    }
}