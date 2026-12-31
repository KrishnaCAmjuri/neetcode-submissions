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
            int idxCounter = 0;
            while (idxCounter < Math.min(prefix.length(), curr.length())) {
                if (curr.charAt(idxCounter) == prefix.charAt(idxCounter)) {
                    idxCounter++;
                } else {
                    break;
                }
            }
            prefix = curr.substring(0, idxCounter);
        }
        return prefix;
    }
}