class Solution {
    public int longestIncreasingPath(int[][] matrix) {
         if (matrix.length == 0) {
            return 0;
        }
        int ROWS = matrix.length, COLUMNS = matrix[0].length;
        int[][] indegreeArr = new int[ROWS][COLUMNS];
        int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                int curr = matrix[r][c];
                for (int[] dir: directions) {
                    int new_r = r + dir[0], new_c = c + dir[1];
                    if (new_r < 0 || new_r >= ROWS || new_c < 0 || new_c >= COLUMNS || matrix[new_r][new_c] >= curr) {
                        continue;
                    }
                    indegreeArr[r][c] += 1;
                }
            }
        }
        Queue<int[]> bfsQueue = new LinkedList<>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                if (indegreeArr[r][c] == 0) {
                    bfsQueue.offer(new int[]{r, c});
                }
            }
        }
        int result = 0;
        while (!bfsQueue.isEmpty()) {
            int size = bfsQueue.size();
            for (int i = 0; i < size; i++) {
                int[] node = bfsQueue.poll();
                int r = node[0], c = node[1];
                int curr = matrix[r][c];
                for (int[] dir: directions) {
                    int new_r = r + dir[0];
                    int new_c = c + dir[1];
                    if (!(new_r < 0 || new_r >= ROWS || new_c < 0 || new_c >= COLUMNS) && matrix[new_r][new_c] > curr) {
                        indegreeArr[new_r][new_c] -= 1;
                        if (indegreeArr[new_r][new_c] == 0) {
                            bfsQueue.offer(new int[]{new_r, new_c});
                        }
                    }
                }
            }
            result++;
        }
        return result;
    }
}
