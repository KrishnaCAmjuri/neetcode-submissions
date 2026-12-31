class Solution {
    public void islandsAndTreasure(int[][] grid) {
        if (grid.length == 0) {
            return;
        }
        int rows = grid.length;
        int columns = grid[0].length;
        Queue<int[]> bfsQueue = new LinkedList<>();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == 0) {
                    bfsQueue.add(new int[]{i, j}); // Add treasure chest coordinates to queue
                }
            }
        }

        int[][] directions = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!bfsQueue.isEmpty()) {
            // We pop the treasure chest coordinates first since they are added to queue first
            // Post that, coordinates with 1 distance from treasure chest will be added to queue
            // Post that, coordinates with 2 and so on..
            int[] node = bfsQueue.poll();
            int r = node[0], c = node[1];
            for (int[] direction: directions) {
                int newR = r + direction[0];
                int newC = c + direction[1];
                if (newR < 0 || newC < 0 || newR >= rows || newC >= columns || grid[newR][newC] != Integer.MAX_VALUE) {
                    continue;
                }
                bfsQueue.add(new int[]{newR, newC});
                grid[newR][newC] = grid[r][c] + 1;
            }
        }
    }
}
