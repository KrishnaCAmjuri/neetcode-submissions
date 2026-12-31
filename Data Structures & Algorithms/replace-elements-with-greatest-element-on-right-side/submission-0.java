class Solution {
    public int[] replaceElements(int[] arr) {
        // Create another array of same size - g
        // Start filling from last
        // Greatest element to it's right for last element is the same value
        // For the prev element, compare between the next element and current and take highest one
        int size = arr.length;
        int[] greater = new int[size];
        greater[size-1] = arr[size-1];
        for (int i = size-2; i >= 0; i--) {
            int next = greater[i+1];
            int nextInArr = arr[i+1];
            greater[i] = Math.max(next, nextInArr);
        }
        for (int i = 0; i < size-1; i++) {
            arr[i] = greater[i];
        }
        arr[size-1] = -1;
        return arr;
    }
}