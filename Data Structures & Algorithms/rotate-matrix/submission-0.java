class Solution {
    public void rotate(int[][] matrix) {
        int rows = matrix.length;
        if (rows == 0) {
            return;
        }
        int columns = matrix[0].length;
        // row[0][0], row[0][1], row[0][2] -> row[0][0], row[1][0], row[2][0]
        // 1, 2, 3 -> 1, 4, 7
        // [[1, 2, 3], [4, 5, 6], [7, 8, 9]] -> [[1, 4, 7], [2, 5, 8], [3, 6, 9]]
        if (rows == columns) {
            // Switch rows and columns
            for (int i = 0; i < rows; i++) {
                for (int j = i; j < rows; j++) {
                    // 0,0; 1,0 <-> 0,1; 2,0 <-> 0,2 : 1st iteration
                    // 1,1; 1,2 <-> 2,1; 2nd iteration
                    // 2,2; 3rd iteration
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }
            
            // Reverse each row
            for (int i = 0; i < rows; i++) {
                int left = 0;
                int right = rows-1;
                while (left <= right) {
                    int temp = matrix[i][left];
                    matrix[i][left] = matrix[i][right];
                    matrix[i][right] = temp;
                    left++;
                    right--;
                }
            }
        }
    }
}
