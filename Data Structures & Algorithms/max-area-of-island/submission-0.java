class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        int ROWS = grid.length, COLS = grid[0].length;
        int maxArea = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == 1) {
                    // Go to all reachable 1s and mark them as 0;
                    int areaOfIsland = markReachableIslandsAs0AndReturnArea(grid, r, c);
                    maxArea = Math.max(areaOfIsland, maxArea);
                }
            }
        }
        return maxArea;
    }

    private int markReachableIslandsAs0AndReturnArea(int[][] grid, int r, int c) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }
        grid[r][c] = 0;
        int result = 1;
        for (int[] direction: directions) {
            result = result + markReachableIslandsAs0AndReturnArea(grid, /* r = */ r + direction[0], /* c = */ c + direction[1]);
        }
        return result;
    }
}
