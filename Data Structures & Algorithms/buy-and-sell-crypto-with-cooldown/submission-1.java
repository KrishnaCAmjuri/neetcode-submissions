class Solution {
    public int maxProfit(int[] prices) {
        int[][] grid = new int[prices.length+2][2]; // index 1 for buying and index 0 for selling
        grid[prices.length][0] = 0;
        grid[prices.length][1] = 0;
        grid[prices.length+1][0] = 0;
        grid[prices.length+1][1] = 0;
        for (int i = prices.length-1; i >= 0; i--) {
            // if buying and including element - go to i-2
            // if selling and including element - go to i-1
            // Represent buying and selling using i = 1 and i = 0
            for (int buying = 1; buying >= 0; buying--) {
                if (buying == 1) {
                    grid[i][1] = Math.max(grid[i+1][0] - prices[i], grid[i+1][1]);
                } else  {
                    grid[i][0] = Math.max(grid[i+2][1] + prices[i], grid[i+1][0]);
                }
            }
        }
        return grid[0][1]; // Initial one is buying
    }
}
