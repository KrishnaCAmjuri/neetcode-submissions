class Solution {
    public int hammingWeight(int n) {
        int countOf1Bits = 0;
        // Left shift operator implies multiplication by 2. Right shift implies division by 2.
        int integerToCalculate = n;
        while (integerToCalculate > 0) {
            if ((integerToCalculate & 1) == 1) {
                countOf1Bits++;
            }
            integerToCalculate = integerToCalculate >> 1;
        }
        return countOf1Bits;
    }
}
