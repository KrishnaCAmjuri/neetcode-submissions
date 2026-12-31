class Solution {
    public int[] replaceElements(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        // Implementation
        int suffix_max = -1;
        for (int i = n-1; i >= 0; i--) {
            ans[i] = suffix_max;
            suffix_max = Math.max(suffix_max, arr[i]);
        }
        return ans;
    }
}