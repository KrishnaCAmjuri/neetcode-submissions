class Solution {
     public int longestCommonSubsequence(String text1, String text2) {
        int[][] grid = new int[text1.length()][text2.length()];
        for (int i = 0; i < text1.length(); i++) {
            for (int j = 0; j < text2.length(); j++) {
                grid[i][j] = -1;
            }
        }
        return longestCommonSubsequenceDf(text1, text2, 0, 0, grid);
    }

    private int longestCommonSubsequenceDf(String text1, String text2, int i, int j, int[][] grid) {
        if (i >= text1.length() || j >= text2.length()) {
            return 0;
        }
        if (grid[i][j] == -1) {
            if (text1.charAt(i) == text2.charAt(j)) {
                grid[i][j] = 1 + longestCommonSubsequenceDf(text1, text2, i+1, j+1, grid);
            } else {
                grid[i][j] = Math.max(
                        longestCommonSubsequenceDf(text1, text2, i+1, j, grid),
                        longestCommonSubsequenceDf(text1, text2, i, j+1, grid));
            }
        }
        return grid[i][j];
    }
}
