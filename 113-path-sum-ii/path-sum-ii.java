class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) {
            return result;
        }
        dfs(root, targetSum, new ArrayList<>(), result);
        return result;
    }

    private void dfs(TreeNode node, int remainingSum, List<Integer> path, List<List<Integer>> result) {
        path.add(node.val);

        if (node.left == null && node.right == null) {
            if (remainingSum == node.val) {
                result.add(new ArrayList<>(path));
            }
        } else {
            if (node.left != null) {
                dfs(node.left, remainingSum - node.val, path, result);
            }
            if (node.right != null) {
                dfs(node.right, remainingSum - node.val, path, result);
            }
        }

        path.remove(path.size() - 1);
    }
}
