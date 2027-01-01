// The inherited read4(char[] buf4) API is provided by the judge.
class Solution extends Reader4 {
    private final char[] buf4 = new char[4];
    private int bufPtr = 0;
    private int bufCnt = 0;

    public Solution() {}

    public int read(char[] buf, int n) {
        int total = 0;
        while (total < n) {
            if (bufPtr == bufCnt) {
                bufCnt = read4(buf4);
                bufPtr = 0;
                if (bufCnt == 0) {
                    break;
                }
            }
            buf[total] = buf4[bufPtr];
            total++;
            bufPtr++;
        }
        return total;
    }
}
