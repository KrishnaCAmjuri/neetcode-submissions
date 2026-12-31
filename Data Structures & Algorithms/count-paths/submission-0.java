class Solution {
    public int uniquePaths(int m, int n) {
        int[][] grid = new int[m][n];
        // Path from 0,0 to m-1,n-1 should be calculated.
        // if m-1, n-1 is the origin and end point, then it will be 1
        // Path count from m-1,n-2 to m-1,n-1 is 1. Path count from m-2,n-1 to m-1,n-1 is 1
        // Path count from m-2,n-2 to m-1,n-1 = Sum of P(m-1,n-2 to m-1,n-1), P(m-2,n-1 to m-1,n-1)
        if (m <= 1 || n <= 1) {
            return 1;
        }
        for (int i = m-1; i >= 0; i--) {
            for (int j = n-1; j >= 0; j--) {
                if ((i == m-1 && j == n-1) || (i == m-2 && j == n-1) || (i == m-1 && j == n-2)) {
                    grid[i][j] = 1;
                } else {
                    if (j+1 < n && i+1 < m) {
                        grid[i][j] = grid[i+1][j] + grid[i][j+1];
                    } else if (i+1 >= m) {
                        grid[i][j] = grid[i][j+1];
                    } else {
                        grid[i][j] = grid[i+1][j];
                    }
                }
            }
        }
        return grid[0][0];
    }
}
