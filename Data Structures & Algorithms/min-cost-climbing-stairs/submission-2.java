class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        for (int i = 0; i < cost.length; i++) {
            dp[i] = -1;
        }
        return Math.min(minCostClimbingStairsDP(cost, 0, dp), minCostClimbingStairsDP(cost, 1, dp));
    }

    private int minCostClimbingStairsDP(int[] cost, int currIndex, int[] dp) {
        if (currIndex >= cost.length) {
            return 0;
        }
        if (dp[currIndex] != -1) {
            return dp[currIndex];
        }
        dp[currIndex] = cost[currIndex] + Math.min(minCostClimbingStairsDP(cost, currIndex+1, dp), minCostClimbingStairsDP(cost, currIndex+2, dp));
        return dp[currIndex];
    }
}
