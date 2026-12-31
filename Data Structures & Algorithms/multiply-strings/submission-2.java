class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) {
            return "0";
        }

        String firstNum = num1;
        String secondNum = num2;
        if (num1.length() < num2.length()) {
            firstNum = num2;
            secondNum = num1;
        }

        char[] firstNumCharArray = firstNum.toCharArray();
        char[] secondNumCharArray = secondNum.toCharArray();

        int firstNumValue = 0;
        for (int i = 0; i < firstNumCharArray.length; i++) {
            firstNumValue = firstNumValue*10 + (firstNumCharArray[i] - '0');
        }

        int secondNumValue = 0;
        for (int i = 0; i < secondNumCharArray.length; i++) {
            secondNumValue = secondNumValue*10 + (secondNumCharArray[i] - '0');
        }
        
        long resultVal = ((long) firstNumValue) * ((long) secondNumValue);

        return String.format("%d", resultVal);
    }
}
