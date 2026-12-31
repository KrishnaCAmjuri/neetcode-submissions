class Solution {
    public boolean isConsecutive(int[] nums) {
        int smallest = 1000000;
        int n = nums.length;
        Set<Integer> numSet = new HashSet<>();
        for (int i: nums) {
            smallest = Math.min(smallest, i);
            numSet.add(i);
        }
        for (int j = smallest+1; j < smallest+n; j++) {
            if (!numSet.contains(j)) {
                return false;
            }
        }
        return true;
    }
}
