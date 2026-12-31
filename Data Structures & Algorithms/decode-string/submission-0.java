class Solution {
    public String decodeString(String s) {
        StringBuilder result = new StringBuilder();
        Stack<String> stringStack = new Stack<>();
        stringStack.push("");
        Stack<Integer> countingStack = new Stack<>();
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else {
                if (k != 0) {
                    countingStack.push(k);
                    k = 0;
                }
                if (c == ']') {
                    if (!stringStack.isEmpty()) {
                        String curr = stringStack.pop();
                        int count = countingStack.pop();
                        StringBuilder newStr = new StringBuilder();
                        newStr.append(String.valueOf(curr).repeat(count));
                        if (!stringStack.isEmpty()) {
                            newStr.insert(0, stringStack.pop());
                        }
                        stringStack.push(newStr.toString());
                    }
                } else if (c == '[') {
                    stringStack.push("");
                } else {
                    if (!stringStack.isEmpty()) {
                        String str = stringStack.pop();
                        str = str + c;
                        stringStack.push(str);
                    }
                }
            }
        }
        while (!stringStack.isEmpty()) {
            result.insert(0, stringStack.pop());
        }
        return result.toString();
    }
}