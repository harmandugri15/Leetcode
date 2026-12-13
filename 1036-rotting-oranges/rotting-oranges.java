class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int k = grid[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k; j++) {
                if(grid[i][j]==2){
                    dfs(grid,i,j,2);
                }
            }
        }
        int maxmins=2;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < k; j++) {
                if(grid[i][j]==1) return -1;
                maxmins=Math.max(maxmins,grid[i][j]);
            }
        }
        return maxmins-2;
    }

    private void dfs(int[][] grid, int r, int c, int minutes) {
        int n = grid.length;
        int k = grid[0].length;
        if (r < 0 || r >= n || c < 0 || c >= k || grid[r][c] == 0) {
            return;
        }
        if (grid[r][c] > 1 && grid[r][c] < minutes) {
            return;
        }
        grid[r][c] = minutes;
        dfs(grid, r + 1, c, minutes + 1);
        dfs(grid, r - 1, c, minutes + 1);
        dfs(grid, r, c + 1, minutes + 1);
        dfs(grid, r, c - 1, minutes + 1);
    }
}
