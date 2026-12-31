class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }

    private void mergeSort(int[] arr, int l, int r) {
        if (l >= r) { return; }
        int m = (l+r)/2;
        mergeSort(arr, l, m);
        mergeSort(arr, m+1, r);
        merge(arr, l, m, r);
    }

    private void merge(int[] arr, int l, int m, int r) {
        // l = left, m = mid point, r = right
        ArrayList<Integer> temp = new ArrayList<>();
        int i = l; // first sorted array start from left
        int j = m+1; // second sorted array start from mid
        while (i <= m && j <= r) {
            // Compare nums between sorted arrays
            if (arr[i] <= arr[j]) {
                temp.add(arr[i]);
                i++;
            } else {
                temp.add(arr[j]);
                j++;
            }
        }
        while (i <= m) {
            temp.add(arr[i]);
            i++;
        }
        while (j <= r) {
            temp.add(arr[j]);
            j++;
        }
        for (i = l; i <= r; i++) {
            arr[i] = temp.get(i-l); // Copy elements from temp(sorted arr) to arr;
        }
    }
}