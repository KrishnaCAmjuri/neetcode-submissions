class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        // Arrays.sort(nums);
        Map<String, Integer> memo = new HashMap<>();
        return findTargetSumWays_backtrack(0, 0, nums, target, memo);
    }
    private int findTargetSumWays_backtrack(int i, int total, int[] nums, int target, Map<String, Integer> memo) {
        if (i == nums.length) {
            if (total == target) {
                return 1;
            } else {
                return 0;
            }
        }
        String key = String.format("%d_%d", i, total);
        if (memo.containsKey(key)) {
            return memo.get(key);
        }
        int result =
                findTargetSumWays_backtrack(i+1, total-nums[i], nums, target, memo) +
                findTargetSumWays_backtrack(i+1, total+nums[i], nums, target, memo);
        memo.put(key, result);
        return result;
    }
}
