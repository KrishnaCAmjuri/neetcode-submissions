class Solution {
    public String minWindow(String s, String t) {
        if (s.isEmpty() || t.isEmpty() || s.length() < t.length()) {
            return "";
        }

        HashMap<Character, Integer> tCountMap = new HashMap<>();
        for (char current: t.toCharArray()) {
            tCountMap.put(current, tCountMap.getOrDefault(current, 0) + 1);
        }
        HashMap<Character, Integer> currentWindowCountMap = new HashMap<>();
        int minLength = Integer.MAX_VALUE;
        int[] resultIndexArr = new int[2];
        int windowStart = 0; // l
        int windowEnd = 0; // r
        int requiredNumberOfCharacters = tCountMap.size();
        int currentNumberOfMatchingCharacterCount = 0;
        
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            currentWindowCountMap.put(current, currentWindowCountMap.getOrDefault(current, 0) + 1);
            if (tCountMap.containsKey(current) &&
                    tCountMap.getOrDefault(current, 0)
                            .equals(currentWindowCountMap.getOrDefault(current, 0))) {
                currentNumberOfMatchingCharacterCount++;
            }
            while (currentNumberOfMatchingCharacterCount == requiredNumberOfCharacters) {
                if ((windowEnd - windowStart + 1) < minLength) {
                    minLength = windowEnd - windowStart + 1;
                    resultIndexArr[0] = windowStart;
                    resultIndexArr[1] = windowEnd;
                }
                char leftEndChar = s.charAt(windowStart);
                currentWindowCountMap.put(leftEndChar, currentWindowCountMap.getOrDefault(leftEndChar, 0) - 1);
                if (tCountMap.containsKey(leftEndChar) && currentWindowCountMap.get(leftEndChar) < tCountMap.get(leftEndChar)) {
                    currentNumberOfMatchingCharacterCount--;
                }
                windowStart++;
            }
            windowEnd++;
        }

        return minLength == Integer.MAX_VALUE ? "" : s.substring(resultIndexArr[0], resultIndexArr[1]+1);
    }
}
