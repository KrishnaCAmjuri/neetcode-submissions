class Solution {
    public List<Integer> majorityElement(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num: nums) {
            count.put(num, count.getOrDefault(num, 0)+1);
            if (count.size() > 2) {
                Map<Integer, Integer> newCount = new HashMap<>();
                for (Map.Entry<Integer, Integer> eachEntry: count.entrySet()) {
                    if (eachEntry.getValue() > 1) {
                        newCount.put(eachEntry.getKey(), eachEntry.getValue()-1);
                    }
                }
                count = newCount;
            }
        } // This gives us the possible two numbers that we need to check
        List<Integer> result = new ArrayList<>();
        for (int key: count.keySet()) {
            int frequency = 0;
            for (int num: nums) {
                if (num == key) {
                    frequency++;
                }
            }
            if (frequency > nums.length/3) {
                result.add(key);
            }
        } // This validates whether frequency is greater than n/3
        return result;
    }
}