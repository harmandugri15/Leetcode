class Solution {
    int mx = 0;

    public int longestUnivaluePath(TreeNode root) {
        dfs(root);
        return mx;
    }

    // Returns the longest univalue path going down from 'node'
    private int dfs(TreeNode node) {
        if (node == null) {
            return 0;
        }

        // 1. Get longest univalue paths from left and right subtrees
        int leftPath = dfs(node.left);
        int rightPath = dfs(node.right);

        // 2. Extend the path only if the child matches the current node's value
        int leftArrow = 0;
        int rightArrow = 0;

        if (node.left != null && node.left.val == node.val) {
            leftArrow = leftPath + 1;
        }
        if (node.right != null && node.right.val == node.val) {
            rightArrow = rightPath + 1;
        }

        // 3. Update global max (path passing through current node)
        mx = Math.max(mx, leftArrow + rightArrow);

        // 4. Return the longer single branch to the parent
        return Math.max(leftArrow, rightArrow);
    }
}
