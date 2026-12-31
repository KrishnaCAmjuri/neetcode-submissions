class Solution {
    public int[] minInterval(int[][] intervals, int[] queries) {
        // For each query value, we want the length of smallest interval that contains this
        // A sweep line approach processes everything in sorted order of time
        List<int[]> events = new ArrayList<>();
        for (int i = 0; i < intervals.length; i++) {
            events.add(new int[]{intervals[i][0], 0, intervals[i][1]-intervals[i][0]+1, i}); // 0 means start
            events.add(new int[]{intervals[i][1], 2, intervals[i][1]-intervals[i][0]+1, i}); // 2 means end
        }
        for (int i = 0; i < queries.length; i++) {
            events.add(new int[]{queries[i], 1, i}); // 1 means query
        }

        // Sort by time and type
        events.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

        int[] answer = new int[queries.length];
        Arrays.fill(answer, -1);

        // Min heap sorting by size, index.
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a[0], b[0]));
        boolean[] inactive = new boolean[intervals.length];

        for (int[] event: events) { // Events sorted according to time, if time is equal, start, query, end order
            if (event[1] == 0) { // Start event
                minHeap.offer(new int[]{event[2], event[3]}); // Size and index are stored for this
            } else if (event[1] == 2) { // End event
                inactive[event[3]] = true; // Marking the index as inactive as we processed the end. It will be popped from minheap if it's inactive
            } else { // Query
                while (!minHeap.isEmpty() && inactive[minHeap.peek()[1]]) {
                    minHeap.poll();
                }
                if (!minHeap.isEmpty()) {
                    answer[event[2]] = minHeap.peek()[0];
                }
            }
        }

        return answer;
    }
}
