class Solution {
    public void sortColors(int[] nums) {
        int zeroPos = 0, onePos = 0;
        for (int twoPos = 0; twoPos < nums.length; twoPos++) {
            int temp = nums[twoPos];
            nums[twoPos] = 2; // Set each index to 2;
            // Override if temp is 1 or 0
            if (temp < 2) {
                nums[onePos++] = 1; // position assigned one and incremented.
            }
            if (temp < 1) {
                nums[zeroPos++] = 0; // position assigned zero and incremented.
            }
        }
    }
}