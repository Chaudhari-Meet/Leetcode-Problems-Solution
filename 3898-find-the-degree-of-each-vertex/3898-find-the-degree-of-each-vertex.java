class Solution {
    public int[] findDegrees(int[][] matrix) {
        int row = matrix.length;
        int[] result = new int[row];
        for(int i=0;i<row;i++){
            int count = 0;
            for(int j = 0;j < row ; j++){
                count += matrix[i][j];
            } 
            result[i] = count;
        }
        return result;
    }
}