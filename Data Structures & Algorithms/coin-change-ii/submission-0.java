class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int[][] dp = new int[coins.length+1][amount+1];
        for (int i = 0; i < coins.length; i++) {
            dp[i][0] = 1; // If amount is 0, there's only one way to reach it. So, it's set to 1 for all indices.
        }
        for (int i = coins.length-1; i >= 0; i--) {
            for (int j = 0; j <= amount; j++) {
                int coinVal = coins[i];
                if (j-coinVal >= 0) {
                    // If we include coinVal, we don't need to skip it since we can include same coin multiple times
                    // If we don't include it, we will go to another index.
                    dp[i][j] = dp[i][j-coinVal] + dp[i+1][j];
                }
            }
        }
        return dp[0][amount]; // We want to know number of different denominations we can reach from 0th index.
    }
}
