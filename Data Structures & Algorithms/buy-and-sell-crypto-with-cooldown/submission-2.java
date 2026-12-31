class Solution {
    public int maxProfit(int[] prices) {
        int dp_buying_1 = 0;
        int dp_selling_1 = 0;
        int dp_buying_2 = 0;
        for (int i = prices.length-1; i >= 0; i--) {
            int dp_buy = Math.max(dp_selling_1 - prices[i], dp_buying_1);
            int dp_sell = Math.max(dp_buying_2 + prices[i], dp_selling_1);
            dp_buying_2 = dp_buying_1;
            dp_buying_1 = dp_buy;
            dp_selling_1 = dp_sell;
        }
        return dp_buying_1;
    }
}
