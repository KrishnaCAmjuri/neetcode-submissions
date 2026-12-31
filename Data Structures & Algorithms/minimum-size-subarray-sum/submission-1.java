class Solution {
    public int minSubArrayLen(int target, int[] nums) {    
        int lastIndex = 0;
        int currentSum = 0;
        int minLength = nums.length+1;
        for (int i = 0; i < nums.length; i++) {
            currentSum += nums[i];
            while (currentSum >= target) {
                minLength = Math.min(minLength, i-lastIndex+1);
                currentSum -= nums[lastIndex];
                lastIndex++;
            }
        }
        return minLength > nums.length ? 0 : minLength;
    }
}