class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;
        for (int i = 0; i <= k; i++) {
            int[] tempPrices = Arrays.copyOf(prices, n);
            for (int[] eachFlight: flights) {
                int s = eachFlight[0], d = eachFlight[1], p = eachFlight[2];
                if (prices[s] == Integer.MAX_VALUE) {
                    continue;
                }
                int cheapPrice = Math.min(prices[s] + p, tempPrices[d]);
                tempPrices[d] = cheapPrice;
            }
            prices = tempPrices;
        }
        return prices[dst] == Integer.MAX_VALUE ? -1 : prices[dst];
    }
}
