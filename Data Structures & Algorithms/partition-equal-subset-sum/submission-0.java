class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        // If total sum is not even number, we can return false;
        for (int num: nums) {
            sum += num;
        }
        if (sum%2 != 0) {
            return false;
        }
        Boolean[][] memo = new Boolean[n][sum/2+1];
        return canPartition_dfs(nums, 0, sum/2, memo);
    }

    private boolean canPartition_dfs(int[] nums, int index, int target, Boolean[][] memo) {
        if (index == nums.length) {
            return target == 0;
        }
        if (target < 0) {
            return false;
        }
        if (memo[index][target] != null) {
            return memo[index][target];
        }
        boolean result =
                canPartition_dfs(nums, index+1, target-nums[index], memo) ||
                        canPartition_dfs(nums, index+1, target, memo);
        memo[index][target] = result;
        return result;
    }
}
