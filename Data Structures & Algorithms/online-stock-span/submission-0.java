class StockSpanner {

    Stack<int[]> stockPrices;

    public StockSpanner() {
        stockPrices = new Stack<>();
    }
    
    public int next(int price) {
        // Idea: if the previous price is less than this price, we can ignore that and add it to this span for this price
        // Whatever comes next, if it's not consecutive, it doesn't matter
        int span = 1;
        while (!stockPrices.isEmpty() && stockPrices.peek()[0] <= price) {
            span += stockPrices.pop()[1];
        }
        stockPrices.push(new int[]{price, span});
        return span;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */