class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int runningSum = 0; // Running sum, sum+num < sum, then reset and start fresh from next num
        for (int num : nums) {
            runningSum += num;
            maxSum = Math.max(runningSum, maxSum);
            if (runningSum < 0) {
                runningSum = 0;
            }
        }
        return maxSum;
    }
}
