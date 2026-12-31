class Solution {
    public void solve(char[][] board) {
        if (board.length == 0) {
            return;
        }
        int rows = board.length;
        int columns = board[0].length;
        Queue<int[]> bfsQueue = new LinkedList<>();
        for (int r = 0; r < rows; r++) {
            if (board[r][0] == 'O') {
                bfsQueue.add(new int[]{r, 0});
            }
            if (board[r][columns-1] == 'O') {
                bfsQueue.add(new int[]{r, columns-1});
            }
        }
        for (int c = 0; c < columns; c++) {
            if (board[0][c] == 'O') {
                bfsQueue.add(new int[]{0, c});
            }
            if (board[rows-1][c] == 'O') {
                bfsQueue.add(new int[]{rows-1, c});
            }
        }
        int[][] directions = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!bfsQueue.isEmpty()) {
            int[] node = bfsQueue.poll();
            int r = node[0], c = node[1];
            board[r][c] = 'T';
            for (int[] direction : directions) {
                int nr = r + direction[0], nc = c + direction[1];
                if (nr < 0 || nc < 0 || nr >= rows || nc >= columns || board[nr][nc] != 'O') {
                    continue;
                }
                bfsQueue.add(new int[]{nr, nc});
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (board[i][j] == 'T') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }
}
