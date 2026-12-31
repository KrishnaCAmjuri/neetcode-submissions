class Solution {

    public String encode(List<String> strs) {
        // Encoding strategy
        // First store length and use # as delimiter to separate
        // Decoding strategy
        // Read first n characters until #, then form a number using it. Traverse exact same amount of number to get string length
        StringBuilder sb = new StringBuilder("");
        for (String each: strs) {
            int length = each.length();
            sb.append(String.valueOf(length)).append("#").append(each);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int index = 0;
        int prevIndex = 0;
        while (index < str.length()) {
            if (str.charAt(index) != '#') {
                index++;
            } else {
                String strSize = str.substring(prevIndex, index);
                int strSizeInt = Integer.valueOf(strSize);
                String each = str.substring(index+1, index+1+strSizeInt);
                result.add(each);
                prevIndex = index+1+strSizeInt;
                index = prevIndex;
            }
        }
        return result;
    }
}
