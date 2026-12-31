class Solution {
    public boolean isDecomposable(String s) {
        // Check length and return early
        // Put l = 0, r = 0 and use two pointer technique
        int l = 0, r = 0;
        int n = s.length(); 
        boolean foundTwoCharSubstring = false;
        while (l < n) {
            char c = s.charAt(l);
            r = l;
            while (r < l+3 && r < n && s.charAt(r) == c) {
                r++;
            }
            if (r != l+3) {
                if (r == l+2 && !foundTwoCharSubstring) {
                    foundTwoCharSubstring = true;
                } else {
                    return false;
                }
            }
            l = r;
        }
        return foundTwoCharSubstring == true;
    }
}
