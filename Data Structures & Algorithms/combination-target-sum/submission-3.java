class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<List<Integer>>();
        combinationSumOptimalSolutionDFS(nums, target, current, result, 0);
        return result;
    }

    private void combinationSumOptimalSolutionDFS(
        int[] nums, int target, List<Integer> current, List<List<Integer>> result, int i) {
        if (target == 0) {
            result.add(new ArrayList<>(current));
            return;
        }
        if (target < 0 || i >= nums.length) {
            return;
        }
        for (int j = i; j < nums.length; j++) {
            if (target - nums[j] < 0) {
                continue;
            }
            current.add(nums[j]);
            combinationSumOptimalSolutionDFS(nums, target - nums[j], current, result, j);
            current.remove(current.size() - 1);
        }
    }
}
