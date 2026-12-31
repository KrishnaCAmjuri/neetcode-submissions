class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        // Implementation
        int suffix_max = arr[n-1];
        for (int i = n-1; i >= 0; i--) {
            if (i == n-1) {
                ans[i] = -1;   
            } else {
                int new_max = Math.max(suffix_max, arr[i]);
                ans[i] = suffix_max;
                suffix_max = new_max;
            }
        }
        return ans;
    }
}