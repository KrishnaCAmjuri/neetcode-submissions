class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Bucket sort algorithm
        List<Integer>[] frequency = new List[nums.length+1];
        for (int i = 0; i < frequency.length; i++) {
            frequency[i] = new ArrayList<>();
        }
        Map<Integer, Integer> numCount = new HashMap<>();
        for (int num: nums) {
            numCount.put(num, numCount.getOrDefault(num, 0)+1);
        }
        for (Map.Entry<Integer, Integer> entry: numCount.entrySet()) {
            frequency[entry.getValue()].add(entry.getKey());
        }
        int[] result = new int[k];
        int index = 0;
        for (int i = frequency.length-1; i >= 0; i--) {
            for (int n: frequency[i]) {
                result[index++] = n;
                if (k == index) {
                    return result;
                }
            }
        }
        return result;
    }
}
