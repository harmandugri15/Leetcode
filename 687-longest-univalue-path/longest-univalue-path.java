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
        int a=ok(root.left,root.val);
        int b=ok(root.right,root.val);
        mx=Math.max(mx,a+b);
        dfs(root.left);
        dfs(root.right);
    }
    public int ok(TreeNode root,int value){
        if(root==null || root.val!=value){
            return 0;
        }
        return 1+ Math.max(ok(root.left,value),ok(root.right,value));
    }
}