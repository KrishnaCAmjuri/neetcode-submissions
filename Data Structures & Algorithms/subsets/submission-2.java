class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>()); // Adding empty integer list to result.
        for (int i = 0; i < nums.length; i++) {
            int resultSize = result.size();
            for (int j = 0; j < resultSize; j++) {
                // Pick each array already added and copy it. Add element at i to it.
                // If only empty in the result, element at first index gets added. Now, you have two subsets [], [nums[0]].
                // Repeat it for all indices.
                List<Integer> curr = new ArrayList<>(result.get(j));
                curr.add(nums[i]);
                result.add(curr);
            }
        }
        return result;
    }
}
