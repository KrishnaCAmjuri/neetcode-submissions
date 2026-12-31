class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        // j can be -1. We store j = -1 at index 0. Indices 0,..,n-1 stored as 1,..,n
        // Due to that, we access memo[i][j+1]
        int[][] memo = new int[n][n+1];
        for (int[] row: memo) {
            Arrays.fill(row, -1);
        }
        // i = current index we are deciding on; j = index of previous element chosen; j = -1 means no element chosen yet.
        // memo[i][j] is LIS from i onwards given nums[j] is last chosen element
        return lengthOfLIS_topDown(0, -1, nums, memo);
    }

    private int lengthOfLIS_topDown(int i, int j, int[] nums, int[][] memo) {
        if (i == nums.length) {
            return 0; // No elements left. So, LIS is 0.
        }
        if (memo[i][j+1] != -1) { // LIS already found for this range
            return memo[i][j+1];
        }
        // Choice 1: Skip nums[i]. This meeans we calculate LIS for i+1, j
        int LIS = lengthOfLIS_topDown(i+1, j, nums, memo);
        if (j == -1 || nums[j] < nums[i]) {
            // Consider nums[i], if j == -1 means no previous element
            // Consider nums[i], if nums[j] < nums[i] meaning it's part of an increasing sequence
            // So, we increase it by 1 and move to next integer in array by changing i to i+1 and j(previous) to i
            int LIS_2 = 1+lengthOfLIS_topDown(i+1, i, nums, memo);
            LIS = Math.max(LIS, LIS_2);
        }
        // Update the value of LIS for this config
        memo[i][j+1] = LIS;
        return LIS;
    }
}
