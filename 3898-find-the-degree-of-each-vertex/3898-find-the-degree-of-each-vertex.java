class Solution {
    public int[] findDegrees(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        if(row <= 1){
            return new int[]{0};
        }
        int[] result = new int[row];
        for(int i=0;i<row;i++){
            int count = 0;
            for(int j = 0;j < col ; j++){
                count += matrix[i][j];
            } 
            result[i] = count;
        }
        return result;
    }
}