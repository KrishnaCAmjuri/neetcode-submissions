class Solution {
    public int[] getConcatenation(int[] nums) {
        int arrSize = nums.length;
        int newArrSize = 2 * nums.length;
        int[] result = new int[newArrSize];
        for (int i = 0; i < newArrSize; i++) {
            result[i] = nums[i%arrSize];
        }
        return result;
    }
}