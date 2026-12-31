class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        if (m == 0) {
            return 0;
        }
        int n = obstacleGrid[0].length;
        if (m == 1) {
            int[] column = obstacleGrid[0];
            for (int each: column) {
                if (each == 1) {
                    return 0;
                }
            }
            return 1;
        }
        if (n == 1) {
            for (int i = 0; i < m; i++) {
                if (obstacleGrid[i][0] == 1) {
                    return 0;
                }
            }
            return 1;
        }
        int[][] grid = new int[m][n];
        for (int i = m-1; i >= 0; i--) {
            for (int j = n-1; j >= 0; j--) {
                if ((i == m-1 && j == n-1) || (i == m-2 && j == n-1) || (i == m-1 && j == n-2)) {
                    if (obstacleGrid[i][j] == 0) {
                        grid[i][j] = 1;
                    } else {
                        grid[i][j] = 0;
                    }
                } else {
                    if (obstacleGrid[i][j] == 1) {
                        grid[i][j] = 0;
                    } else {
                        if (i+1 < m && j+1 < n) {
                            grid[i][j] = grid[i+1][j] + grid[i][j+1];
                        } else if (i+1 == m) {
                            grid[i][j] = grid[i][j+1];
                        } else {
                            grid[i][j] = grid[i+1][j];
                        }
                    }
                }
            }
        }
        return grid[0][0];
    }
}