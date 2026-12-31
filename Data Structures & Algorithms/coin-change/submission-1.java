class Solution {
    public int coinChange(int[] coins, int amount) {
       Map<Integer, Integer> minCoinsForAmount = new HashMap<>();
        int minCoinsReq = coinChange_dfs(coins, amount, minCoinsForAmount);
        return (minCoinsReq != Integer.MAX_VALUE && minCoinsReq >= 0) ? minCoinsReq : -1;
    }

    private int coinChange_dfs(int[] coins, int targetAmount, Map<Integer, Integer> minCoinsForAmount) {
        if (targetAmount == 0) {
            return 0;
        }
        if (minCoinsForAmount.containsKey(targetAmount)) {
            return minCoinsForAmount.get(targetAmount);
        }
        int result = Integer.MAX_VALUE;
        for (int coin: coins) {
            if (targetAmount - coin >= 0) {
                int dfsRes = coinChange_dfs(coins, targetAmount-coin, minCoinsForAmount);
                if (dfsRes != Integer.MAX_VALUE) {
                    result = Math.min(result, 1 + dfsRes);
                }
            }
        }
        minCoinsForAmount.put(targetAmount, result);
        return result;
    }
}
