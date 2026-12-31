class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Map<Integer, Boolean> memo = new HashMap<>();
        memo.put(s.length(), true);
        return wordBreak_topDownDp(s, wordDict, memo, 0);
    }

    private boolean wordBreak_topDownDp(String s, List<String> wordDict, Map<Integer, Boolean> memo, int i) {
        if (memo.containsKey(i)) {
            return memo.get(i);
        }
        for (String word: wordDict) {
            if (i+word.length() <= s.length() && s.substring(i, i+word.length()).equals(word)) {
                if (wordBreak_topDownDp(s, wordDict, memo, i+word.length())) {
                    memo.put(i, true);
                    return true;
                }
            }
        }
        memo.put(i, false);
        return false;
    }
}
