class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0],b[0]));
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        for (int[] each: intervals) {
            int[] previous = result.get(result.size()-1);
            if (each[0] <= previous[1]) {
                result.get(result.size()-1)[1] = Math.max(previous[1], each[1]);
            } else {
                result.add(each);
            }
        }
        return result.toArray(new int[result.size()][2]);
    }
}
