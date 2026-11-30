class Solution {
    public void rotate(int[][] matrix) {
        int m = matrix.length;
        int top = 0;
        int bottom = m-1;
        while(top<bottom){
            for(int col=0;col<m;col++){
                int temp = matrix[top][col];
                matrix[top][col] = matrix[bottom][col];
                matrix[bottom][col]  = temp;
            }
            top++;
            bottom--;
        }
           for (int row = 0; row < m; row++) {
            for (int col = row + 1; col < m; col++) {
                int temp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = temp;
            }
        } 


    }
}