class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        if (m == 0) {
            return false;
        }
        int n = board[0].length;
        boolean[][] visited = new boolean[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (exist_backtracking(board, word, i, j, 0, visited)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean exist_backtracking(char[][] board, String word, int i, int j, int wordIndex, boolean[][] visited) {
        if (wordIndex == word.length()) {
            return true;
        }
        if ((i >= board.length ||
                j >= board[0].length ||
                i < 0 || j < 0) ||
                visited[i][j] ||
                board[i][j] != word.charAt(wordIndex)) {
            return false;
        }
        visited[i][j] = true;
        wordIndex++;
        boolean doesItExist = exist_backtracking(board, word, i+1, j, wordIndex, visited) ||
                exist_backtracking(board, word, i-1, j, wordIndex, visited) ||
                exist_backtracking(board, word, i, j+1, wordIndex, visited) ||
                exist_backtracking(board, word, i, j-1, wordIndex, visited);
        visited[i][j] = false;
        return doesItExist;
    }
}
