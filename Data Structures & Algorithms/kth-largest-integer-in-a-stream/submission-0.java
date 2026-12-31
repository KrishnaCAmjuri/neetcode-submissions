class KthLargest {
    PriorityQueue<Integer> minHeap;

    int kValue = 0; // In order to retrieve kth largest everytime. We just need to keep k elements in the minheap

    public KthLargest(int k, int[] nums) {
        minHeap = new PriorityQueue<>();
        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
        kValue = k;
    }
    
    public int add(int val) {
        minHeap.add(val);
        while (minHeap.size() > kValue) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}
