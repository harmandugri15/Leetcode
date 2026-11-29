class Solution {
    int count = 0;

    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) return 0;
        dfs(root, 0L, targetSum);
        pathSum(root.left, targetSum);
        pathSum(root.right, targetSum);
        
        return count;
    }

    public void dfs(TreeNode root, long currsum, int target) {
        if (root == null) return;

        currsum += root.val;
        if (currsum == target) {
            count++;
        }

        dfs(root.left, currsum, target);
        dfs(root.right, currsum, target);
    }
}
