/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for (Interval interval: intervals) {
            treeMap.put(interval.start, treeMap.getOrDefault(interval.start, 0)+1);
            treeMap.put(interval.end, treeMap.getOrDefault(interval.end, 0)-1);
        }
        int runningSum = 0;
        int result = 0;
        for (int key: treeMap.keySet()) {
            runningSum += treeMap.get(key);
            result = Math.max(runningSum, result);
        }
        return result;
    }
}
