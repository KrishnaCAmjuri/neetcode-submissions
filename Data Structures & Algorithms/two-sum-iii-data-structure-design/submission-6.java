class TwoSum {
    private List<Integer> nums;

    public TwoSum() {
        this.nums = new ArrayList<>();
    }

    public void add(int number) { // Add this number to the list so that the list is always sorted
        int l = 0, r = nums.size();
        // Use binary search to figure out the index at which we can insert this number
        while (l < r) {
            int mid = l + (r-l)/2; // mid point
            if (nums.get(mid) < number) {
                // number to insert is greater 
                l = mid+1;
            } else {
                r = mid;
            }
        }
        nums.add(l, number);
    }
    
    public boolean find(int value) {
        // Use two pointer approach
        int l = 0, r = nums.size()-1;
        while (l < r) {
            long total = (long)nums.get(l) + (long)nums.get(r);
            if (value > total) {
                l++;
            } else if (value < total) {
                r--;
            } else {
                return true;
            }
        }
        return false;
    }
}
