class Solution {
    public boolean search(int[] nums, int target) {
        int size = nums.length;
        int index = -1;
        for (int i = 1; i < size; i++) {
            if (nums[i] < nums[i-1]) {
                index = i;
                break;
            }
        }
        if (index == -1) {
            index = 0;
        }
        // Rotate array by n-index times to get correct positions
        int n = size - index;
        int[] newNums = new int[size];
        for (int i = 0; i < size; i++) {
            newNums[(i+n)%size] = nums[i];
        }
        System.out.println(Arrays.toString(newNums));
        // Binary search
        int left = 0, right = size-1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (newNums[mid] == target) {
                return true;
            } else if (newNums[mid] < target) {
                left = mid+1;
            } else {
                right = mid-1;
            }
        }
        return false;
    }
}