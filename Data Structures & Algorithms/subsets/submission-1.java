class Solution {
    private void generateSubsetDFS(int[] nums, int index, List<Integer> subset, List<List<Integer>> result) {
        if (index == nums.length) {
            result.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[index]);
        generateSubsetDFS(nums, index+1, subset, result);
        subset.remove(subset.size() - 1);
        generateSubsetDFS(nums, index+1, subset, result);
    }
    
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        generateSubsetDFS(nums, 0, subset, result);
        return result;
    }
}
