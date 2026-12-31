class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] minCostToClimbArray = new int[cost.length];
        for (int i = 0; i < cost.length; i++) {
            minCostToClimbArray[i] = -1;
        }
        if (cost.length == 0) {
            return 0;
        } else if (cost.length == 1) {
            return cost[0];
        }
        return Math.min(minCostClimbingStairsRecursion(0, cost, 0, minCostToClimbArray), minCostClimbingStairsRecursion(0, cost, 1, minCostToClimbArray));
    }

    private int minCostClimbingStairsRecursion(int currentCost, int[] cost, int currIndex, int[] dp) {
        if (currIndex >= cost.length) {
            return currentCost;
        }
        if (dp[currIndex] != -1) {
            return dp[currIndex];
        }
        currentCost = currentCost + cost[currIndex];
        return Math.min(
            minCostClimbingStairsRecursion(currentCost, cost, currIndex+1, dp),
            minCostClimbingStairsRecursion(currentCost, cost, currIndex+2, dp)
        );
    }
}
