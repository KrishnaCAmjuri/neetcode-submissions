class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        backtrackForCombinationSum(nums, target, cur, res, 0);
        return res;
    }

    private void backtrackForCombinationSum(int[] nums, int target, List<Integer> cur, List<List<Integer>> result, int i) {
        if (target == 0) {
            result.add(new ArrayList(cur));
            return;
        }
        if (target < 0 || i >= nums.length) {
            return;
        }
        cur.add(nums[i]);
        backtrackForCombinationSum(nums, target - nums[i], cur, result, i);
        cur.remove(cur.size() - 1); // Remove last added number ??
        backtrackForCombinationSum(nums, target, cur, result, i+1);
    }
}
