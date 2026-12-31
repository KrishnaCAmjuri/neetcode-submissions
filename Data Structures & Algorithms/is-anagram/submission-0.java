class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> sCharCount = new HashMap<>();
        Map<Character, Integer> tCharCount = new HashMap<>();
        for (char c: s.toCharArray()) {
            sCharCount.put(c, sCharCount.getOrDefault(c, 0)+1);
        }
        for (char c: t.toCharArray()) {
            tCharCount.put(c, tCharCount.getOrDefault(c, 0)+1);
        }
        return sCharCount.equals(tCharCount);
    }
}
