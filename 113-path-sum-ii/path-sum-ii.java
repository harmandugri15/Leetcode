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
    List<List<Integer>> result=new ArrayList<>();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
       
        List<Integer> a=new ArrayList<>();
        dfs(root,0,a,targetSum);
        return result;
    }
    public void dfs(TreeNode root,int currsum,List<Integer> arr,int target){
        if(root==null){
            return;
        }
        currsum+=root.val;
        arr.add(root.val);
        if(root.left==null && root.right==null && currsum==target){
            result.add(new ArrayList(arr));
        }
        else{
            dfs(root.left,currsum,arr,target);
            dfs(root.right,currsum,arr,target);
        }
        arr.remove(arr.size()-1);
    }
}