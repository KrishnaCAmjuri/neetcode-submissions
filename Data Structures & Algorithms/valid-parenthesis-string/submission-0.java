class Solution {
    public boolean checkValidString(String s) {
        int leftMin = 0, leftMax = 0;
        for (char c: s.toCharArray()) {
            if (c == '(') {
                leftMin++;
                leftMax++;
            } else if (c == ')') {
                leftMin--;
                leftMax--;
            } else {
                leftMin--; // '*' treated as ')'
                leftMax++; // '*' treated as '('
            }
            if (leftMax < 0) { // Happens only when closing paranthesis is greater than opening
                return false;
            }
            if (leftMin < 0) { // This happens when leftMax >= 0 and number of '*' greater than opening
                leftMin = 0; // Reset to 0 to consider '*' as empty in this case
            }
        }
        return leftMin == 0;
    }
}
