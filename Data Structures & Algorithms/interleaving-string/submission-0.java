class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();
        if (m+n != s3.length()) {
            return false;
        }
        Boolean[][] dp = new Boolean[m+1][n+1];
        return isInterleave_recursion_topDownDp_dfs(0,0,0,s1,s2,s3,dp);
    }
    private boolean isInterleave_recursion_topDownDp_dfs(
            int i, int j, int k, String s1, String s2, String s3, Boolean[][] dp) {
        if (k == s3.length()) {
            return i == s1.length() && j == s2.length();
        }
        if (dp[i][j] != null) {
            return dp[i][j];
        }
        boolean result = false;
        if (i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            result = isInterleave_recursion_topDownDp_dfs(i+1, j, k+1, s1, s2, s3, dp);
        }
        if (!result && j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            // If we already got result as true above, we don't need to check again
            result = isInterleave_recursion_topDownDp_dfs(i, j+1, k+1, s1, s2, s3, dp);
        }
        dp[i][j] = result;
        return result;
    }
}
