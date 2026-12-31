class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>(new Comparator<int[]>() {
            @Override
            public int compare(int[] a, int[] b) {
                // b > a implies b comes before a.
                // b < a implies a comes before b.
                // This means it's a max heap.
                return b[0] - a[0]; // Based on values. Not on indices
            }
        }); // Heap logic: check if b[0] > a[0]
        int[] output = new int[nums.length - k + 1]; // size of output array is based on how many sliding windows are formed.
        int idx = 0;
        for (int i = 0; i < nums.length; i++) {
            heap.offer(new int[]{nums[i], i}); // new int[]{0, 0} - Array of value at index and index. In the heap, arrays are organized according to value of array at index.
            // nums = 8, k = 3; i = 3 means i - k = 0;
            if (i >= k - 1) { // We reached the ending of the first sliding window
                while (heap.peek()[1] <= i - k) { // Check index of the max heap. If index is less than i - k, that means it's outside the current sliding window
                    heap.poll(); // Remove any max elements that are outside sliding window. If max element is found inside sliding window, we break the while loop.
                }
                output[idx++] = heap.peek()[0]; // Max element inside sliding window
            }
        }
        return output;
    }
}
