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
     List<List<Integer>> result=new ArrayList();
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<Integer> arr=new ArrayList<>();
        dfs(root,0,targetSum,arr);
        return result;
    }
    public void dfs(TreeNode root,int currsum,int target,List<Integer> arr){
        if(root==null){
            return;
        }
        currsum+=root.val;
        arr.add(root.val);
        if(root.left==null && root.right==null){
            if(currsum==target){
                result.add(new ArrayList<>(arr));
            }
        }
        dfs(root.right,currsum,target,arr);
        dfs(root.left,currsum,target,arr);
        arr.remove(arr.size()-1);
    }
}