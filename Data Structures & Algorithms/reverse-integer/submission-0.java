class Solution {
    public int reverse(int x) {
        long reversedInteger = 0;
        int currentInt = Math.abs(x);
        while (currentInt > 0) {
            reversedInteger = 10 * reversedInteger + currentInt % 10;
            currentInt = currentInt / 10;
        }
        if (reversedInteger < Integer.MIN_VALUE || reversedInteger > Integer.MAX_VALUE) {
            return 0;
        }
        return (x > 0 ? 1 : -1) * (int) reversedInteger;
    }
}
