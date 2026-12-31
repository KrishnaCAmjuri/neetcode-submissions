class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        kSum(nums, 4, 0, target, result, current);
        return result;
    }

    private void kSum(int[] nums, int k, int start, long target, List<List<Integer>> result, List<Integer> current) {
        if (k == 2) {
            int left = start, right = nums.length-1;
            while (left < right) {
                long sum = (long)nums[left] + nums[right];
                if (sum < target) {
                    left++;
                } else if (sum > target) {
                    right--;
                } else {
                    result.add(new ArrayList<>(current));
                    result.get(result.size()-1).add(nums[left]);
                    result.get(result.size()-1).add(nums[right]);
                    left++;
                    right--;
                    while(left < right && nums[left] == nums[left-1]) {
                        left++;
                    }
                    while(left < right && nums[right] == nums[right+1]) {
                        right--;
                    }
                }
            }
            return;
        }

        for (int i = start; i < nums.length-k+1; i++) {
            if (i > start && nums[i] == nums[i-1]) {
                continue;
            }
            current.add(nums[i]);
            kSum(nums, k-1, i+1, target-nums[i], result, current);
            current.remove(current.size()-1);
        }
    }
}