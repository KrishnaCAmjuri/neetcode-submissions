class Solution {
    public int missingNumber(int[] nums) {
        int xorOfAllNumsInInputArr = 0;
        for(int i: nums) {
            xorOfAllNumsInInputArr = xorOfAllNumsInInputArr ^ i;
        }
        for (int i = 0; i <= nums.length; i++) {
            xorOfAllNumsInInputArr = xorOfAllNumsInInputArr ^ i;
        }
        int missingNumber = xorOfAllNumsInInputArr;
        return missingNumber;
    }
}
