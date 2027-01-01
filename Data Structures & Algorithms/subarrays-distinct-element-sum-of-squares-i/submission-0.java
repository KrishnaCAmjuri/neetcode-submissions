class Solution {
    public int sumCounts(List<Integer> nums) {
        // Create all possible subarrays from this nums array
        int n = nums.size();
        int result = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                Set<Integer> seen = new HashSet<>(); // Changing this to array gives all possible subarrays
                for (int k = i; k <= j; k++) {
                    seen.add(nums.get(k)); // This gives all possible subarrays that contains only distinct elements
                }
                result += (seen.size()*seen.size());
            }
        }
        return result;
    }
}
