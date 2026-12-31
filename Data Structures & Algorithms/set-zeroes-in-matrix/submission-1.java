class Solution {
    public void setZeroes(int[][] matrix) {
        int rows = matrix.length;
        if (rows == 0) {
            return;
        }
        int columns = matrix[0].length;
        boolean[][] markedAsZeroMatrix = new boolean[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (!markedAsZeroMatrix[i][j] && matrix[i][j] == 0) {
                    for (int k = 0; k < columns; k++) {
                        if (matrix[i][k] != 0) {
                            markedAsZeroMatrix[i][k] = true;
                        }
                        matrix[i][k] = 0;
                    }
                    for (int k = 0; k < rows; k++) {
                        if (matrix[k][j] != 0) {
                            markedAsZeroMatrix[k][j] = true;
                        }
                        matrix[k][j] = 0;
                    }
                }
            }
        }
    }
}
