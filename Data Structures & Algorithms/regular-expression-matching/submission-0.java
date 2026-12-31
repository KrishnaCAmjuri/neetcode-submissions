class Solution {
    public boolean isMatch(String s, String p) {
        return isMatch_topDownDp_dfs(0,0,s,p,new Boolean[s.length()+1][p.length()+1]);
    }
    private boolean isMatch_topDownDp_dfs(int i, int j, String s, String p, Boolean[][] dp) {
        if (j == p.length()) {
            return i == s.length();
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        boolean match = i < s.length() && (p.charAt(j) == '.' || p.charAt(j) == s.charAt(i));
        if (j+1 < p.length() && p.charAt(j+1) == '*') {
            boolean result = isMatch_topDownDp_dfs(i, j+2, s, p, dp) || (match && isMatch_topDownDp_dfs(i+1, j, s, p, dp));
            dp[i][j] = result;
            return result;
        }
        if (match) {
            boolean result = isMatch_topDownDp_dfs(i+1,j+1,s,p,dp);
            dp[i][j] = result;
            return result;
        }
        dp[i][j] = false;
        return false;
    }
}
