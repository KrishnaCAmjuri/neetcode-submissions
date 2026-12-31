class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer, Integer> mostRecentIndex = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (mostRecentIndex.containsKey(nums[i]) && Math.abs(mostRecentIndex.get(nums[i]) - i) <= k) {
                return true;
            }
            mostRecentIndex.put(nums[i], i);
        }
        return false;
    }
}