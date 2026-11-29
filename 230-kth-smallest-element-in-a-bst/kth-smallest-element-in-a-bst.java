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
    public int kthSmallest(TreeNode root, int k) {
        Queue<Integer> st=new LinkedList<>();
        dfs(root,st);

        while(!st.isEmpty()){
            int c=st.poll();
            k--;
            if(k==0){
                return c;
            }
        }
        return -1;
    }
    public void dfs(TreeNode root,Queue<Integer> st){
        if(root==null){
            return;
        }
        dfs(root.left,st);
        st.offer(root.val);
        dfs(root.right,st);
    }
}