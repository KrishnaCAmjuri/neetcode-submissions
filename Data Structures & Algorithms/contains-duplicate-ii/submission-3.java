class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashSet<Integer> slidingWindow = new HashSet<>();
        int lastIndex = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i - lastIndex > k) {
                slidingWindow.remove(nums[lastIndex]);
                lastIndex += 1;
            }
            if (slidingWindow.contains(nums[i])) {
                return true;
            }
            slidingWindow.add(nums[i]);
        }
        return false;
    }
}