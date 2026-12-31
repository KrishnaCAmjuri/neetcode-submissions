class Solution {
    public int reverse(int x) {
        int absX = Math.abs(x);
        long reversedInteger = rec(absX, 0);
        if (reversedInteger < Integer.MIN_VALUE || reversedInteger > Integer.MAX_VALUE) {
            return 0;
        }
        return (x > 0 ? 1 : -1) * (int) reversedInteger;
    }

     private long rec(int n, long rev) {
        if (n == 0) {
            return rev;
        }
        int remainder = n%10;
        long newRev = 10*rev + remainder;
        int newN = n / 10;
        return rec(newN, newRev);
    }
}
