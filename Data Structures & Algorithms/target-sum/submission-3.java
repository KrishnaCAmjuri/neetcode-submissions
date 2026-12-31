class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer, Integer> currDp = new HashMap<>(); // total to count map
        currDp.put(0, 1); // Without using any numbers, only 1 way to reach 0
        for (int num: nums) {
            Map<Integer, Integer> nextDp = new HashMap<>();
            for (Map.Entry<Integer, Integer> entry: currDp.entrySet()) {
                int total = entry.getKey();
                int count = entry.getValue();
                int plusTotal = total + num;
                nextDp.put(plusTotal, nextDp.getOrDefault(plusTotal, 0)+count);
                int minusTotal = total - num;
                nextDp.put(minusTotal, nextDp.getOrDefault(minusTotal, 0)+count);
            }
            currDp = nextDp;
        }
        return currDp.getOrDefault(target, 0);
    }
}
