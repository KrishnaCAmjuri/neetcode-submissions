class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        HashMap<String, List<String>> letterCombinationMap = new HashMap<>(){{
            put("1", List.of());
            put("2", List.of("a", "b", "c"));
            put("3", List.of("d", "e", "f"));
            put("4", List.of("g", "h", "i"));
            put("5", List.of("j", "k", "l"));
            put("6", List.of("m", "n", "o"));
            put("7", List.of("p", "q", "r", "s"));
            put("8", List.of("t", "u", "v"));
            put("9", List.of("w", "x", "y", "z"));
        }};
        letterCombinations_backtracking(digits, result, letterCombinationMap, new StringBuilder(), 0);
        return result;
    }

    private static void letterCombinations_backtracking(
        String digits,
        List<String> result,
        HashMap<String, List<String>> letterCombinationMap,
        StringBuilder currentStringBuilder,
        int currIndex) {
        if (currIndex == digits.length()) {
            if (!currentStringBuilder.isEmpty()) {
                result.add(currentStringBuilder.toString());
            }
            return;
        }
        for (String each: letterCombinationMap.get(String.valueOf(digits.charAt(currIndex)))) {
            currentStringBuilder.append(each);
            letterCombinations_backtracking(digits, result, letterCombinationMap, currentStringBuilder, currIndex+1);
            currentStringBuilder.deleteCharAt(currentStringBuilder.length()-1);
        }
    }
}
