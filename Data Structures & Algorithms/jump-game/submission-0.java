class Solution {
    public boolean canJump(int[] nums) {
        // Check if the previous index can reach last index. If it can, check if the indices before that can reach that
        int goal = nums.length - 1;
        for (int i = nums.length-2; i >= 0; i--) {
            if (i + nums[i] >= goal) {
                goal = i;
            }
        }
        return goal == 0;
    }
}
