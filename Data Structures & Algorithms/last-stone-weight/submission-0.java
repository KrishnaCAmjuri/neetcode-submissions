class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        for (int stoneWeight: stones) {
            maxHeap.offer(stoneWeight);
        }
        while (maxHeap.size() > 1) {
            int x = maxHeap.poll();
            if (maxHeap.isEmpty()) {
                return x;
            }
            int y = maxHeap.poll();
            if (x != y) {
                int newVal = Math.abs(x - y);
                maxHeap.offer(newVal);
            }
        }
        if (!maxHeap.isEmpty()) {
            return maxHeap.peek();
        }
        return 0;
    }
}
