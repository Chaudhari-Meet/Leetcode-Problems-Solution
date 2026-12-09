class Solution {
    public void DFS(int[][] image , int i , int j, int color , int original){
        if(i<0 || j<0 || i > image.length - 1 || j > image[0].length - 1 || image[i][j] != original){
            return;
        }
        image[i][j] = color;
        DFS(image,i+1,j,color,original);
        DFS(image,i-1,j,color,original);
        DFS(image,i,j+1,color,original);
        DFS(image,i,j-1,color,original);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        if(color == image[sr][sc]){return image;}
        DFS(image,sr,sc,color,original);
        return image;
    }
}