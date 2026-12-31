class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> numCount = new HashMap<>();
        for (int num: nums) {
            numCount.put(num, numCount.getOrDefault(num,0)+1);
        }
        PriorityQueue<Integer> integerPriorityQueue = new PriorityQueue<>(Comparator.comparingInt(numCount::get).reversed());
        for (int num: numCount.keySet()) {
            integerPriorityQueue.offer(num);
        }
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = integerPriorityQueue.poll();
        }
        return result;
    }
}
