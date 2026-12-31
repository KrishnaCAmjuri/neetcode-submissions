class Solution {
    public int numDecodings(String s) {
        int[] resultAtEachIndex = new int[s.length()+1];
        Arrays.fill(resultAtEachIndex, -1);
        resultAtEachIndex[s.length()] = 1;
        // Map<Integer, Integer> resultAtEachIndex = new HashMap<>();
        // resultAtEachIndex.put(s.length(), 1);
        return numDecodings_recursion(s, 0, resultAtEachIndex);
    }

    private int numDecodings_recursion(String s, int i, int[] resultAtEachIndex) {
        if (resultAtEachIndex[i] != -1) {
            return resultAtEachIndex[i];
        }
        if (s.charAt(i) == '0') {
            return 0;
        }
        int result = numDecodings_recursion(s, i+1, resultAtEachIndex);
        if (i < s.length()-1 && 
        (s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i+1) <= '6'))) {
            result += numDecodings_recursion(s, i+2, resultAtEachIndex);
        }
        resultAtEachIndex[i] = result;
        return result;
    }

    private int dfs(String s, int i, Map<Integer, Integer> dp) {
        if (dp.containsKey(i)) {
            return dp.get(i);
        }
        if (s.charAt(i) == '0') {
            return 0;
        }

        int res = dfs(s, i + 1, dp);
        if (i + 1 < s.length() && (s.charAt(i) == '1' ||
           s.charAt(i) == '2' && s.charAt(i + 1) < '7')) {
            res += dfs(s, i + 2, dp);
        }
        dp.put(i, res);
        return res;
    }
}
