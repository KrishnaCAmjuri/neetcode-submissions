class Solution {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        int count = 0;
        for (int i = 0; count < n; i++) {
            int currentIndex = i;
            int prev = nums[i];
            do {
                int nextIndex = (currentIndex + k) % n;
                int temp = nums[nextIndex];
                nums[nextIndex] = prev;
                prev = temp;
                currentIndex = nextIndex;
                count++;
            } while (i != currentIndex);
        }
    }
}