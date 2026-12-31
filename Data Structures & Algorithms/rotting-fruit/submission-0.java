class Solution {
    public int orangesRotting(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        int rows = grid.length;
        int columns = grid[0].length;
        Queue<int[]> bfsQueue = new LinkedList<>(); // 0 index will have row, 1 index will have column, 2 - level
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == 2) { // rotten fruit
                    bfsQueue.add(new int[]{i, j, 0});
                }
            }
        }
        int[][] directions = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int finalLevel = 0;
        while (!bfsQueue.isEmpty()) {
            int[] node = bfsQueue.poll();
            int r = node[0], c = node[1], level = node[2];
            finalLevel = level;
            for (int[] direction : directions) {
                int newR = r + direction[0], newC = c + direction[1];
                if (newR < 0 || newC < 0 || newR >= rows || newC >= columns || grid[newR][newC] != 1) {
                    continue;
                }
                grid[newR][newC] += 1;
                bfsQueue.add(new int[]{newR, newC, level + 1});
            }
        }
        int fresh = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == 1) {
                    fresh++;
                }
            }
        }
        return fresh > 0 ? -1 : finalLevel;
    }
}
