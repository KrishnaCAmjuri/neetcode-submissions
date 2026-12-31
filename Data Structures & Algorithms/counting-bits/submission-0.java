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

    public int[] countBits(int n) {
        int[] countOf1Bits = new int[n + 1];
        // number of 1 bit in 3 = number of 1 bit in 2 + number of 1 bit in 1
        // number of 1 bit in 5 = number of 1 bit in 4 + 1
        for (int i = 0; i < countOf1Bits.length; i++) {
            countOf1Bits[i] = hammingWeight(i);
        }
        return countOf1Bits;
    }
}
