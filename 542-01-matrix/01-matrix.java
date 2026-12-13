class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n=mat.length;
        int k=mat[0].length;
        int[][] ans=new int[n][k];

        for(int i=0;i<n;i++){
            for(int j=0;j<k;j++){
                int count=0;
                if(mat[i][j]==1){
                    ans[i][j]=dfs(mat,i,j,count,Integer.MAX_VALUE);
                }
            }
        }
        return ans;
    }
    public int dfs(int[][] mat,int i,int j,int count,int minDist){
        int n=mat.length;
        int k=mat[0].length;
        if(i<0 || j<0 || i>=n || j>=k || mat[i][j] == -1 || count >= minDist){
            return minDist;
        }
        if (mat[i][j] == 0) {
            return count;
        }

        // 3. Mark current cell as visited to avoid infinite loops
        mat[i][j] = -1;

        // 4. Take the MINIMUM of all 4 directions instead of adding them
        minDist = Math.min(minDist, dfs(mat, i + 1, j, count + 1, minDist));
        minDist = Math.min(minDist, dfs(mat, i - 1, j, count + 1, minDist));
        minDist = Math.min(minDist, dfs(mat, i, j + 1, count + 1, minDist));
        minDist = Math.min(minDist, dfs(mat, i, j - 1, count + 1, minDist));

        // 5. Backtrack: restore the cell to 1 for future searches
        mat[i][j] = 1;

        return minDist;
    }
}