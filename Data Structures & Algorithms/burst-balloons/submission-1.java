class Solution {
    public int maxCoins(int[] nums) {
        int n = nums.length;
        int[] newNums = new int[n+2];
        newNums[0] = newNums[n+1] = 1;
        for (int i = 0; i < n; i++) {
            newNums[i+1] = nums[i];
        }

        int[][] dp = new int[n+2][n+2]; // It's n+2, n+2 of size
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                dp[i][j] = -1; // Why only entries till dp[n][n] are filled what about entries in last row/column
            }
        }

        // This is because we only care about 1 to n for rows and columns
        // After attaching 1 to both ends of array, l and r becomes 1 and n
        return maxCoins_topDown_dp_dfs(newNums, 1, n, dp);
    }
    private int maxCoins_topDown_dp_dfs(int[] nums, int l, int r, int[][]dp) {
        if (l>r) {
            return 0;
        }
        if (dp[l][r] != -1) {
            return dp[l][r];
        }
        dp[l][r] = 0;
        for (int i = l; i <= r; i++) {
            int coins = nums[l-1] * nums[i] * nums[r+1];
            coins += maxCoins_topDown_dp_dfs(nums, l, i-1, dp) + maxCoins_topDown_dp_dfs(nums, i+1, r, dp);
            dp[l][r] = Math.max(dp[l][r], coins);
        }
        return dp[l][r];
    }
}
