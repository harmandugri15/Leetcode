class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int startingColor=image[sr][sc];
        if (startingColor == color) {
            return image;
        }

        int n=image.length;
        int k=image[0].length;
        dfs(image,sr,sc,color,startingColor);
        return image;
    }

    public void dfs(int[][] image,int row,int col,int color,int startingColor){
        int n=image.length;
        int k=image[0].length;

        
        if(row<0 || col<0 || row>=n || col>=k || image[row][col]!=startingColor){
            return;
        }
        image[row][col]=color;

        dfs(image,row+1,col,color,startingColor);
        dfs(image,row-1,col,color,startingColor);
        dfs(image,row,col+1,color,startingColor);
        dfs(image,row,col-1,color,startingColor);
    }
}