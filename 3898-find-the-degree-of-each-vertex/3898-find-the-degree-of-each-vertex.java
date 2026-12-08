class Solution {
    public int[] findDegrees(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        if(row <= 1){
            return new int[]{0};
        }
        int[] result = new int[row];
        for(int i=0;i<row;i++){
            for(int j = 0;j < col ; j++){
                result[i] += matrix[i][j];
            } 
        }
        return result;
    }
}