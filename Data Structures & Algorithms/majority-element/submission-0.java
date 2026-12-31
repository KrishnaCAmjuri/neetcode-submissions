class Solution {
    public int majorityElement(int[] nums) {
        int result = nums[0];
        int count = 1;
        for (int num: nums) {
            if (count == 0) {
                result = num;
            }
            if (result == num) {
                count++;
            } else {
                count--;
            }
        };
        return result;
    }
}