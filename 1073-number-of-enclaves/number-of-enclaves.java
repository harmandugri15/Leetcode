class Solution {
    public int numEnclaves(int[][] grid) {
        int n=grid.length;
        int k=grid[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<k;j++){
                boolean onboundary=(i==0 || j==0 || i==n-1 || j==k-1);
                if(onboundary && grid[i][j]==1){
                    dfs(grid,i,j);
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<k;j++){
                if(grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }
    public void dfs(int[][] grid,int i,int j){
        int n=grid.length;
        int k=grid[0].length;
        if(i<0 || j<0 || i>=n || j>=k || grid[i][j]!=1){
            return;
        }
        grid[i][j]=0;
        dfs(grid,i+1,j);
        dfs(grid,i-1,j);
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
    }
}