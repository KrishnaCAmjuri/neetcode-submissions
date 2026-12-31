class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left = 0;
        int result = 0;
        HashMap<Character, Integer> characterIntegerHashMap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (characterIntegerHashMap.containsKey(s.charAt(i))) {
                left = Math.max(characterIntegerHashMap.get(s.charAt(i))+1, left);
            }
            characterIntegerHashMap.put(s.charAt(i), i);
            result = Math.max(result, i - left + 1);
        }
        return result;
    }
}
