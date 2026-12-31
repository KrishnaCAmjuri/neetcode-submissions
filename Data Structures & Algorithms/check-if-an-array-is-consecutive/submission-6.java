class Solution {
    public boolean isConsecutive(int[] nums) {
        int min = nums[0];
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        int i = 0;
        while (i < n) {
            int index = nums[i]-min;
            if (index >= n) { // number outside the range
                return false;
            }
            if (index == i) {
                i++; // increment and go to next
            } else if (nums[index] == nums[i]) {
                return false; // Repeated numbers
            } else {
                // Swap so that after the swap nums[i] will contain nums[index], so that in the next run, calculation will be done for that index
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;
            }
        }
        return true;
    }
}
