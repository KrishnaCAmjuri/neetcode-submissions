class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i = 0;
        while(i < n) {
            if (nums[i] <= 0 || nums[i] > n) {
                i++;
                continue;
            }
            int index = nums[i]-1;
            if (nums[i] == nums[index]) {
                i++; // no need to swap
            } else {
                int temp = nums[index];
                nums[index] = nums[i];
                nums[i] = temp;
            }
        }
        for (i = 0; i < n; i++) {
            if (nums[i] != i+1) {
                return i+1;
            }
        }
        return i+1;
    }
}