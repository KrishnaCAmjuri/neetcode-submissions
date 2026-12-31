class Solution {
    public int characterReplacement(String s, int k) {
        int result = 0;
        HashMap<Character, Integer> count = new HashMap<>();
        int left = 0;
        int maxCharCount = 0;
        for (int i = 0; i < s.length(); i++) { // i is right index
            count.put(s.charAt(i), count.getOrDefault(s.charAt(i), 0) + 1);
            maxCharCount = Math.max(maxCharCount, count.get(s.charAt(i)));
            while ((i - left + 1) - maxCharCount > k) {
                count.put(s.charAt(left), count.get(s.charAt(left)) - 1);
                left++;
            }
            result = Math.max(result, i - left + 1);
        }
        return result;
    }
}
