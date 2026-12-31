class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0],b[0]));
        int result = 0;
        int prevEnd = intervals[0][1];
        for (int i = 1; i < intervals.length; i++) {
            int start = intervals[i][0];
            int end = intervals[i][1];
            if (start >= prevEnd) { // non overlapping
                prevEnd = end;
            } else {
                result++;
                 // If it overlapped, then we have to consider taking lowest value of end
                 // This is so that we maintain max difference between current end and next start
                prevEnd = Math.min(end, prevEnd);
            }
        }
        return result;
    }
}
