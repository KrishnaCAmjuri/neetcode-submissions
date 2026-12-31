class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dp[i], -1);
        }
        return minDistance_topDownDp_dfs(0, 0, word1, word2, dp);
    }
    private static int minDistance_topDownDp_dfs(int i, int j, String word1, String word2, int[][] dp) {
        if (i == word1.length()) {
            return word2.length() - j;
        }
        if (j == word2.length()) {
            return word1.length() - i;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        if (word1.charAt(i) == word2.charAt(j)) {
            dp[i][j] = minDistance_topDownDp_dfs(i+1, j+1, word1, word2, dp);
            return dp[i][j];
        }
        int result_delete_from_word1 = minDistance_topDownDp_dfs(i+1, j, word1, word2, dp); // i+1 means skipping char
        int result_insert_to_word1 = minDistance_topDownDp_dfs(i, j+1, word1, word2, dp); // j+1 means char in word2 inserted into word1
        int result_replace_in_word1 = minDistance_topDownDp_dfs(i+1, j+1, word1, word2, dp); // i+1, j+1 means char in word1 replaced by char in word2
        int result = Math.min(result_delete_from_word1, Math.min(result_insert_to_word1, result_replace_in_word1)) + 1;
        dp[i][j] = result;
        return dp[i][j];
    }
}
