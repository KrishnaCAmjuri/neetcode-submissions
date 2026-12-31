class Solution {
    public String removeVowels(String s) {
        Set<Character> vowelSet = new HashSet<>(Set.of('a','i','e','o','u'));
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!vowelSet.contains(c)) {
                result.append(c);
            }
        }
        return result.toString();
    }
}
