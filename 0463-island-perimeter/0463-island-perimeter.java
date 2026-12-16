class Solution {
    public int islandPerimeter(int[][] grid) {
        int ans=0;
        int rl=grid.length;
        int cl=grid[0].length;
        for (int row=0;row<rl;row++){
            for(int col=0;col<cl;col++){
                int t=4;
                if (grid[row][col]==0){continue;}
                if (row>0 && grid[row-1][col]==1){t--;}
                if (row<(rl-1) && grid[row+1][col]==1){t--;}
                if (col>0 && grid[row][col-1]==1){t--;}
                if (col<(cl-1) && grid[row][col+1]==1){t--;}
                ans+=t;
            }
        }
        return ans;
    }
}