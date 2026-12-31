class NumMatrix {
    int[][] prefixSumMatrix;
    
    public NumMatrix(int[][] matrix) {
        int ROWS = matrix.length;
        int COLUMNS = matrix[0].length;
        // prefixSum for matrix[r][c] is stored inside prefixSumMatrix[r+1][c+1]
        prefixSumMatrix = new int[ROWS+1][COLUMNS+1];
        for (int r = 0; r < ROWS; r++) {
            int prefixSum = 0;
            for (int c = 0; c < COLUMNS; c++) {
                prefixSum += matrix[r][c];
                prefixSumMatrix[r+1][c+1] = prefixSum + prefixSumMatrix[r][c+1];
            }
        }
    }
    
    public int sumRegion(int row1, int col1, int row2, int col2) {
        // prefix sum stored in prefixSumMatrix at index r+1, c+1
        int nr1 = row1+1, nc1 = col1+1, nr2 = row2+1, nc2 = col2+1;
        return
            prefixSumMatrix[nr2][nc2]
                - prefixSumMatrix[nr1-1][nc2]
                - prefixSumMatrix[nr2][nc1-1]
                + prefixSumMatrix[nr1-1][nc1-1];
    }
}

/**
 * Your NumMatrix object will be instantiated and called as such:
 * NumMatrix obj = new NumMatrix(matrix);
 * int param_1 = obj.sumRegion(row1,col1,row2,col2);
 */