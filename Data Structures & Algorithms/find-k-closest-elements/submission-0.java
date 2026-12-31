class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> result = new ArrayList<>();
        int n = arr.length;
        int l = 0, r = n-1;
        while (r - l >= k) {
            if (Math.abs(x-arr[l]) <= Math.abs(x-arr[r])) {
                r--;
            } else {
                l++;
            }
        }
        for (int i = l; i <= r; i++) {
            result.add(arr[i]);
        }
        return result;
    }
}