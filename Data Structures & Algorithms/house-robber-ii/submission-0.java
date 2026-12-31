class Solution {
    public int rob(int[] nums) {
        int size = nums.length;
        if (size == 0){
            return 0;
        }
        if (size == 1) {
            return nums[0];
        }
        // If we select first house, we can't select last house. If we don't select first house, we can select last house.
        // Range = 0 to size-1, Range = 1 to size
        return Math.max(
                maxAmountOfMoneyThatCanBeRobbed(nums, 0, size-2),
                maxAmountOfMoneyThatCanBeRobbed(nums, 1, size-1)
        );
    }

    private int maxAmountOfMoneyThatCanBeRobbed(int[] nums, int startIndex, int endIndex) {
        int size = endIndex - startIndex + 1;
        if (size == 0) {
            return 0;
        }
        if (size == 1) {
            return nums[startIndex];
        }
        int[] dp = new int[size];
        dp[0] = nums[startIndex];
        dp[1] = Math.max(nums[startIndex], nums[startIndex+1]);
        for (int i = startIndex+2; i <= endIndex; i++) {
            int j = i - startIndex;
            dp[j] = Math.max(dp[j-1], nums[i]+dp[j-2]);
        }
        return dp[size-1];
    }
}
