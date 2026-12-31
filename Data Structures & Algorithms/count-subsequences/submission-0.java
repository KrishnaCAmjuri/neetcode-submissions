class Solution {
    public int numDistinct(String s, String t) {
        int[][] dp = new int[s.length()+1][t.length()+1];
        if (t.length() > s.length()) {
            return 0;
        }
        for (int i= 0; i <= s.length(); i++) {
            Arrays.fill(dp[i], -1);
        }
        return numDistinct_topDownDp_dfs(0,0,s,t,dp);
    }
    private int numDistinct_topDownDp_dfs(int i, int j, String s, String t, int[][] dp) {
        if (j == t.length()) {
            return 1;
        }
        if (i == s.length()) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        int result = numDistinct_topDownDp_dfs(i+1, j, s, t, dp);
        if (s.charAt(i) == t.charAt(j)) {
            result += numDistinct_topDownDp_dfs(i+1, j+1, s, t, dp);
        }
        dp[i][j] = result;
        return result;
    }
}
