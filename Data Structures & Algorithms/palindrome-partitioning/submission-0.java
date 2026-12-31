class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        partition_backtracking(s, 0, 0, new ArrayList<>(), result);
        return result;
    }

    private void partition_backtracking(String s, int j, int i, List<String> part, List<List<String>> result) {
        if (i >= s.length()) {
            if (i == j) {
                result.add(new ArrayList<>(part));
            }
            return;
        }
        if (isPalindrome(s, j, i)) {
            part.add(s.substring(j, i+1));
            partition_backtracking(s, i+1, i+1, part, result);
            part.remove(part.size()-1);
        }
        partition_backtracking(s, j, i+1, part, result);
    }

     private boolean isPalindrome(String s, int l, int r) {
        while (l < r) {
            if (s.charAt(l) != s.charAt(r)) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }
}
