class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) {
            return "";
        }
        if (strs.length == 1) {
            return strs[0];
        } 
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            String curr = strs[i];
            String prev = strs[i-1];
            int idxCounter = 0;
            while (idxCounter < curr.length() && idxCounter < prev.length()) {
                if (curr.charAt(idxCounter) == prev.charAt(idxCounter)) {
                    idxCounter++;
                } else {
                    break;
                }
            }
            String currPrefix = curr.substring(0, idxCounter);
            System.out.println(currPrefix);
            if (prefix.length() > currPrefix.length()) {
                prefix = currPrefix;
            }
        }
        return prefix;
    }
}