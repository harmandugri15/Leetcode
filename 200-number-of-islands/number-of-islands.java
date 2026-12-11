class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        if(grid.length==0 || grid==null){
            return 0;
        }
        int is=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1'){
                    is++;
                    dfs(grid,i,j);
                }
            }
        }
        return is;
    }
    public void dfs(char[][] grid,int row,int col){
        int n=grid.length;
        int k=grid[0].length;
        if(row<0 || col <0 || row>=n || col>=k || grid[row][col]=='0'){
            return;
        }
        grid[row][col]='0';
        dfs(grid,row+1,col);
        dfs(grid,row-1,col);
        dfs(grid,row,col+1);
        dfs(grid,row,col-1);
    }
}