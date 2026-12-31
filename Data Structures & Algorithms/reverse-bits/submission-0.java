class Solution {
    public int reverseBits(int n) {
        // There are 32 bit positions. We need to make changes to all 32 positions for this. Since there are only 32 changes, it will be O(1).
        int result = 0;
        // Right shift operator >> means divided by 2
        // Left shift operator << means multiply by 2
        for (int i = 0; i < 32; i++) {
            int currentBit = (n >> i) & 1;
            result = result + (currentBit << (31 - i));
        }
        return result;
    }
}
