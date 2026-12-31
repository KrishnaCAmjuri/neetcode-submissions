class Solution {
    public boolean isDecomposable(String s) {
        int l = 0;
        int n = s.length(); 
        int twos = 0;
        while (l < n) {
            int r = l;
            int c = s.charAt(l);
            while (r < n && s.charAt(r) == c) {
                r++;
            }
            int rem = (r-l)%3;
            if (rem == 1) {
                return false; // Groups of 3s and one group of 2 is allowed
            }
            if (rem == 2) {
                twos++;
            }
            l = r;
        }
        return twos == 1;
    }
}
