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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result=new ArrayList<>();
        Queue<TreeNode> q=new LinkedList<>();
        if(root==null){
            return result;
        }
        q.add(root);
        int level=0;
        while(!q.isEmpty()){
            List<Integer> arr=new ArrayList<>();
            int size=q.size();
            for(int i=0;i<size;i++){
                TreeNode a=q.poll();
                arr.add(a.val);
                if(a.left!=null){
                    q.offer(a.left);
                }
                if(a.right!=null){
                    q.offer(a.right);
                }
            }
            if(level%2==0){
                result.add(arr);
            }
            else{
                Collections.reverse(arr);
                result.add(arr);
            }
            level++;
        }
        return result;
    }
}