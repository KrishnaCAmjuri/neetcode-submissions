// The inherited read4(char[] buf4) API is provided by the judge.
class Solution extends Reader4 {
    public Solution() {}

    public int read(char[] buf, int n) { 
        // input array char[] buf is an empty array
        // File exists within that read4 method
        // We copy n characters from that file to this input buf
        char[] buf4 = new char[4];
        int total = 0;
        while (total < n) {
            int count = read4(buf4); // This copies 4 characters from file to buf4
            if (count == 0) {
                break;
            }
            int toCopy = Math.min(count, n - total); // Check min number of characters we can copy
            for (int i = 0; i < toCopy; i++) {
                buf[total] = buf4[i];
                total++;
            }
            if (count < 4) {
                break;
            }
        }
        return total;
    }
}
