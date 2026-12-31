class Solution {
    public int rob(int[] nums) {
        int size = nums.length;
        if (size == 0){
            return 0;
        }
        if (size == 1) {
            return nums[0];
        }
        return Math.max(
                maxAmountOfMoneyThatCanBeRobbed_linear(nums, 0, size-2),
                maxAmountOfMoneyThatCanBeRobbed_linear(nums, 1, size-1)
        );
    }

    private int maxAmountOfMoneyThatCanBeRobbed_linear(int[] nums, int startIndex, int endIndex) {
        int size = endIndex - startIndex + 1;
        if (size == 0) {
            return 0;
        }
        if (size == 1) {
            return nums[startIndex];
        }
        int maxRobbedAmount_iMinus2 = nums[startIndex]; // Max amount robbed till i-2
        int maxRobbedAmount_iMinus1 = Math.max(nums[startIndex], nums[startIndex+1]); // Max amount robbed till i-1
        for (int i = startIndex + 2; i <= endIndex; i++) {
            int max = Math.max(maxRobbedAmount_iMinus1, nums[i] + maxRobbedAmount_iMinus2);
            maxRobbedAmount_iMinus2 = maxRobbedAmount_iMinus1;
            maxRobbedAmount_iMinus1 = max;
        }
        return maxRobbedAmount_iMinus1;
    }
}
