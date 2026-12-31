class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        char[][] board = new char[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }
        solveNQueens_hashSet_recursion(0, result, board, new HashSet<>(), new HashSet<>(), new HashSet<>());
        return result;
    }

    private void solveNQueens_hashSet_recursion(
        int r,
        List<List<String>> result,
        char[][] board,
        Set<Integer> column,
        Set<Integer> posDiag,
        Set<Integer> negDiag) {
        // Property of indices in a diagonal in square matrix. r + c is constant for positive diagonal, r - c is constant for negative diagonal
        if (r == board.length) {
            List<String> possibility = new ArrayList<>();
            for (int i = 0; i < board.length; i++) {
                String rowplacement = String.copyValueOf(board[i]);
                possibility.add(rowplacement);
            }
            result.add(possibility);
            return;
        }
        for (int c = 0; c < board.length; c++) {
            if (column.contains(c) || posDiag.contains(r+c) || negDiag.contains(r-c)) {
                continue;
            }
            board[r][c] = 'Q';
            column.add(c);
            posDiag.add(r+c);
            negDiag.add(r-c);

            solveNQueens_hashSet_recursion(r+1, result, board, column, posDiag, negDiag);

            board[r][c] = '.';
            column.remove(c);
            posDiag.remove(r+c);
            negDiag.remove(r-c);
        }
    }
}
