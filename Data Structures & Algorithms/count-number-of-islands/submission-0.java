class Solution {
    public int numIslands(char[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        int ROWS = grid.length, COLS = grid[0].length;
        int islands = 0;
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (grid[r][c] == '1') {
                    // Go to all reachable 1s and mark them as 0;
                    markReachableIslandsAs0(grid, r, c);
                    islands++;
                }
            }
        }
        return islands;
    }

    private void markReachableIslandsAs0(char[][] grid, int r, int c) {
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        if (r < 0 || c < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == '0') {
            return;
        }
        grid[r][c] = '0';
        for (int[] direction: directions) {
            markReachableIslandsAs0(grid, /* r = */ r + direction[0], /* c = */ c + direction[1]);
        }
    }
}
