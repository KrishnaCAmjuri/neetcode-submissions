class Solution {
    public int getSum(int a, int b) {
        while (b != 0) {
            int result = a ^ b;
            int carry = a & b;
            a = result;
            b = carry << 1;
        }
        return a;
    }
}
