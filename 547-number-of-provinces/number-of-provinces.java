class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n=isConnected.length;
        boolean vis[] =new boolean[n];
        int p=0;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                p++;
                dfs(isConnected,vis,i);
            }
        }
        return p;
    }

    public void dfs(int[][] isConnected, boolean[] vis, int city){
        vis[city]=true;
        for(int neighbor=0;neighbor<isConnected.length;neighbor++){
            if(isConnected[city][neighbor]==1 && !vis[neighbor]){
                dfs(isConnected,vis,neighbor);
            }
        }
    }
}