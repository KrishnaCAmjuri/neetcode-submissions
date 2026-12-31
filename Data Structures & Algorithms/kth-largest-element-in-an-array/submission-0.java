class Solution {
    public int findKthLargest(int[] nums, int k) {
        return quickSelectUsingRecursion(nums, 0, nums.length - 1, nums.length - k);
    }

    private static int quickSelectUsingRecursion(int[] nums, int left, int right, int k) {
        int pivot = nums[right];
        int p = left;
        for (int i = left; i < right; i++) {
            if (nums[i] <= pivot) {
                int temp = nums[p];
                nums[p] = nums[i];
                nums[i] = temp;
                p++;
            }
            // This goes on till all elements less than pivot are swapped so that they are on left side.
            // The position of elements greater than pivot value stay the same.
            // By end of this iteration, value of p will be the last index value that is not smaller than or equal to
            // pivot value.
        }

        int temp = nums[p];
        nums[p] = nums[right];
        nums[right] = temp;
        // By swapping the p value with value of pivot, we are making p the last index in which all elements are less
        // than or equal to p. This will give us the kth smallest element. if p == k, then nums[p] is the one.

        if (p > k) {
            return quickSelectUsingRecursion(nums, left, p-1, k);
        } else if (p < k) {
            return quickSelectUsingRecursion(nums, p+1, right, k);
        } else {
            return nums[p];
        }
    }
}
