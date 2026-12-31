class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        if (heights.length == 0) {
            return new ArrayList<>();
        }
        int rows = heights.length;
        int columns = heights[0].length;
        // [0, n-1], [m-1, 0] are two points where water flows to both oceans
        // Keep two separate matrices are checking whether point can reach pac or atlantic ocean
        // Do two bfs - one for checking if points can reach pacific ocean, other for checking if points can reach atl
        boolean[][] pacific = new boolean[rows][columns];
        boolean[][] atlantic = new boolean[rows][columns];
        Queue<int[]> pacificQueue = new LinkedList<>();
        Queue<int[]> atlanticQueue = new LinkedList<>();
        for (int c = 0; c < columns; c++) {
            pacificQueue.add(new int[]{0, c});
            atlanticQueue.add(new int[]{rows-1, c});
        }
        for (int r = 0; r < rows; r++) {
            atlanticQueue.add(new int[]{r, columns-1});
            pacificQueue.add(new int[]{r, 0});
        }
        pacificAtlantic_bfs(heights, pacific, pacificQueue);
        pacificAtlantic_bfs(heights, atlantic, atlanticQueue);

        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (pacific[i][j] && atlantic[i][j]) {
                    result.add(List.of(i, j));
                }
            }
        }

        return result;
    }

    private void pacificAtlantic_bfs(int[][] heights, boolean[][] ocean, Queue<int[]> oceanQueue) {
        int[][] directions = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!oceanQueue.isEmpty()) {
            int[] pos = oceanQueue.poll();
            int r = pos[0], c = pos[1];
            ocean[r][c] = true;
            for (int[] eachDir: directions) {
                int newR = r + eachDir[0], newC = c + eachDir[1];
                if (newR < 0 || newC < 0 || newR >= heights.length || newC >= heights[0].length || ocean[newR][newC] || heights[newR][newC] < heights[r][c]) {
                    continue;
                }
                oceanQueue.add(new int[]{newR, newC});
            }
        }
    }
}
