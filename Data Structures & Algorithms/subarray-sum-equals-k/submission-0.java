class Solution {
    public int subarraySum(int[] nums, int k) {
        int res = 0, curSum = 0;
        Map<Integer, Integer> prefixSums = new HashMap<>();
        prefixSums.put(0, 1); // For sum = 0, exactly 1 earlier position has that count
        for (int num: nums) {
            curSum += num; // Current sum is calculated
            int diff = curSum - k; // Diff means difference of current sum with result k
            // This implies if prefixSums has this frequency for diff, we add it to result 
            res += prefixSums.getOrDefault(diff, 0);
            // Add currSum occurence count to HashMap
            prefixSums.put(curSum, prefixSums.getOrDefault(curSum, 0) + 1);
        }
        return res;
    }
}
