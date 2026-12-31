class Solution {
    public int maxProfit(int[] prices) {
        Map<String, Integer> memo = new HashMap<>();
        return maxProfit(prices, true, 0, memo);
    }
    private static int maxProfit(int[] prices, boolean buying, int index, Map<String, Integer> memo) {
        if (index >= prices.length) {
            return 0;
        } 
        String key = String.format("$d_b", index, buying);
        if (memo.containsKey(key)) {
            memo.get(key);
        }
        int result = maxProfit(prices, buying, index+1, memo);
        if (buying) {
            result = Math.max(result, maxProfit(prices, false, index+1, memo) - prices[index]); 
        } else {
            result = Math.max(result, maxProfit(prices, true, index+2, memo) + prices[index]);
        }
        return result;
    }
}
