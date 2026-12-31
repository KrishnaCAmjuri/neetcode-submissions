class Solution {
    public int maxProduct(int[] nums) {
        int result = nums[0];
        int currMin = 1, currMax = 1;
        for (int num: nums) {
            int temp = currMax * num;
            currMax = Math.max(Math.max(num*currMax, num*currMin), num); // If currMin is negative and num is negative, currMin may become max
            currMin = Math.min(Math.min(temp, currMin*num), num); // Same logic
            result = Math.max(result, currMax);
        }
        return result;
    }
}
