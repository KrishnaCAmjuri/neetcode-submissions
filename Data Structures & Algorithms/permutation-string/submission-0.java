class Solution {
    private int convertToInt(char inputChar) {
        return (((int) inputChar) - 97);
    }
    public boolean checkInclusion(String s1, String s2) {
        if (s1.isEmpty() || s2.isEmpty() || s1.length() > s2.length()) {
            return false;
        }
        // Number of alphabets - 26.
        int[] s1CountArray = new int[26];
        Arrays.fill(s1CountArray, 0);
        int[] s2CountArray = new int[26];
        Arrays.fill(s2CountArray, 0);

        // Convert alphabet to number using ascii. ascii code of a is 97
        for (char c: s1.toCharArray()) {
            s1CountArray[convertToInt(c)] += 1;
        }

        int s2CharCount = s2.length();
        int counter = 0;
        for (int i = 0; i < s2CharCount; i++) {
            char current = s2.charAt(i);
            if (counter == s1.length()) {
                s2CountArray[convertToInt(s2.charAt(i - s1.length()))] -= 1;
                counter--;
            }
            s2CountArray[convertToInt(current)] += 1;
            System.out.println("s1CountArray: " + Arrays.toString(s1CountArray));
            System.out.println("s2CountArray: " + Arrays.toString(s2CountArray));
            if (Arrays.equals(s1CountArray, s2CountArray)) {
                return true;
            }
            counter++;
        }
        return false;
    }
}
