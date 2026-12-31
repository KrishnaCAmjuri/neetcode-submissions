class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        subsetsWithDup_backtracking(
                result,
                new ArrayList<>(),
                nums,
                0
        );
        return result;
    }

    private void subsetsWithDup_backtracking(
            List<List<Integer>> result, List<Integer> curr, int[] nums, int currentIndex) {
        if (currentIndex == nums.length) {
            result.add(new ArrayList<>(curr));
            return;
        }
        curr.add(nums[currentIndex]);
        subsetsWithDup_backtracking(result, curr, nums, currentIndex+1);
        curr.remove(curr.size()-1);

        while (currentIndex+1 < nums.length && nums[currentIndex] == nums[currentIndex+1]) {
            currentIndex++;
        }
        subsetsWithDup_backtracking(result, curr, nums, currentIndex+1);
    }
}
