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
    int dm=0;
    public int diameterOfBinaryTree(TreeNode root) {
        ok(root);
        return dm;
    }
    public int ok(TreeNode root){
        if(root==null){
            return 0;
        }
        int leftH=ok(root.left);
        int rightH=ok(root.right);
        dm=Math.max(leftH+rightH,dm);
        return 1+Math.max(leftH,rightH);
    }
}