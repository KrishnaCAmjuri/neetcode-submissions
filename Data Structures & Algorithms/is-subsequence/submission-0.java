class Solution {
    public boolean isSubsequence(String s, String t) {
        // Two pointers approach should be good enough for this
        int i = 0;
        int j = 0;
        while (i < s.length()) {
            while (j < t.length()) {
                if (s.charAt(i) == t.charAt(j)) {
                    // same char found. increment i and break the loop
                    i++;
                    j++;
                    break;
                } else {
                    j++;
                }
            }
            if (j == t.length()) {
                // Reached end of outer loop
                break;
            }
        }
        return i == s.length();
    }
}