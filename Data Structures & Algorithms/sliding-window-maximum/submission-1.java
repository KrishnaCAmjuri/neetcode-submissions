class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] output = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>(); // Create a double ended queue. We store indices in this.
        for (int i = 0; i < n; i++) {
            // Remove indices that are out of the current window
            if (!deque.isEmpty() && deque.peekFirst() < i - k + 1) {
                deque.pollFirst();
            }
            // Remove indices whose corresponding values are less than nums[i].
            // They are not useful because nums[i] is larger and will last longer.
            while(!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
                deque.pollLast(); // This operation ensures that only the largest element in the current sliding window remains.
            }
            // Add the current index to the deque.
            deque.offerLast(i);
            // When the window has hit size k, record the maximum (which is at the front).
            if (i >= k - 1) {
                output[i - k + 1] = nums[deque.peekFirst()];
            }
        }
        return output;
    }
}
