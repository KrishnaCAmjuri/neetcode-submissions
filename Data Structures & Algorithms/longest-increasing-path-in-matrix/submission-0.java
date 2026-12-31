class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        if (matrix.length == 0) {
            return 0;
        }
        int ROWS = matrix.length;
        int COLUMNS = matrix[0].length;
        int result = 0;
        Map<String, Integer> memo = new HashMap<>();
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLUMNS; c++) {
                result = Math.max(result, longestIncreasingPath_bottomUpDp_dfs(matrix, r, c, Integer.MIN_VALUE, memo));
            }
        }
        return result;
    }
    private static int longestIncreasingPath_bottomUpDp_dfs(int[][] matrix, int r, int c, int prev,
                                                            Map<String, Integer> memo) {
        int ROWS = matrix.length;
        int COLUMNS = matrix[0].length;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        if (r < 0 || r >= ROWS || c < 0 || c >= COLUMNS || matrix[r][c] <= prev) {
            return 0;
        }
        String key = String.format("%d_%d", r, c);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        int curr = matrix[r][c];
        int result = 1;
        for (int[] direction: directions) {
            int newR = r + direction[0], newC = c + direction[1];
            result = Math.max(result, 1 + longestIncreasingPath_bottomUpDp_dfs(matrix, newR, newC, curr, memo));
        }
        memo.put(key, result);
        return result;
    }
}
