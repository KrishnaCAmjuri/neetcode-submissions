class Solution {
    public int swimInWater(int[][] grid) {
        if (grid.length == 0) {
            return 0;
        }
        int m = grid.length, n = grid[0].length;

        boolean[][] visited = new boolean[m][n];
        for (boolean[] eachVisited: visited) {
            Arrays.fill(eachVisited, false);
        }

        int[][] directions = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};

        PriorityQueue<int[]> minHeapForPath = new PriorityQueue<>(Comparator.comparing(t -> t[0]));
        minHeapForPath.offer(new int[]{grid[0][0], 0, 0});
        visited[0][0] = true;

        while (!minHeapForPath.isEmpty()) {
            int[] node = minHeapForPath.poll();
            int swimTime = node[0], x = node[1], y = node[2];
            if (x == m-1 && y == n-1) {
                return swimTime;
            }
            for (int[] direction: directions) {
                int newX = x + direction[0], newY = y + direction[1];
                if (newX >= 0 && newY >= 0 && newX < m && newY < n && !visited[newX][newY]) {
                    visited[x][y] = true;
                    int newSwimTime = Math.max(swimTime, grid[newX][newY]);
                    minHeapForPath.offer(new int[]{newSwimTime, newX, newY});
                }
            }
        }

        return m*n; 
    }
}
