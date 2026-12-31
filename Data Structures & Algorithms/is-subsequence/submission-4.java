class Solution {
    public boolean isSubsequence(String s, String t) {
        int m = t.length();
        int n = s.length();
        if (m == 0) {
            return n == 0;
        }
        if (m < n) {
            return false;
        }
        // init cache 
        int[][] store = new int[m][26];
        for (int i = 0; i < m; i++) {
            Arrays.fill(store[i], -1);
        }
        store[m-1][t.charAt(m-1)-'a'] = m-1; // Set index of last element to the cache
        for (int i = m-2; i >= 0; i--) {
            store[i] = Arrays.copyOf(store[i+1], 26);
            store[i][t.charAt(i)-'a'] = i;
        } // store[i] contains index of each char if it exists >= this particular index of string t

        int i = 0, j = 0;
        while (i < n && j < m) {
            int index = store[j][s.charAt(i) - 'a'];
            if (index == -1) {
                return false;
            }
            j = index+1;
            i++;
        }

        return i == n;
    }
}