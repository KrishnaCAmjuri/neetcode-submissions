class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] taskCountForEachCharacter = new int[26];
        for (char current : tasks) {
            taskCountForEachCharacter[current - 'A'] += 1;
        }

        // Use Max heap for storing each count for task separately
        PriorityQueue<Integer> taskCountTracker = new PriorityQueue<>(Comparator.reverseOrder());
        for (int eachTaskCount: taskCountForEachCharacter) {
            if (eachTaskCount > 0) {
                taskCountTracker.add(eachTaskCount);
            }
        }

        // Local counter variable to keep track of time
        int time = 0;

        // Use queue to keep lastExecutedTask tracker. int[2], index 0 contains count and index 1 contains time
        Queue<int[]> lastExecutedTaskTracker = new LinkedList<>();

        while (!lastExecutedTaskTracker.isEmpty() || !taskCountTracker.isEmpty()) {
            time++; // Increment time at every iteration
            if (taskCountTracker.isEmpty()) {
                // If there are no more task types to execute,
                // It means we need to check if tasks in queue can be taken up
                // So, we peek the time of first element in queue. We forward the time to that part directly
                // The next if block takes care of adding this back to heap.
                time = lastExecutedTaskTracker.peek()[1];
            } else {
                int count = taskCountTracker.poll() - 1; // Get the first element from heap and decrement count by 1.
                if (count > 0) {
                    lastExecutedTaskTracker.add(new int[]{count, time+n});
                    // Add it to queue so that we keep track of tasks to execute that are not in heap.
                }
            }
            if (!lastExecutedTaskTracker.isEmpty() && lastExecutedTaskTracker.peek()[1] == time) {
                // We are checking if the first element in the queue is matching current time.
                // If it matches, it means that we can execute that task type again. So, we add it back to max heap
                taskCountTracker.add(lastExecutedTaskTracker.poll()[0]);
            }
        }

        return time;
    }
}
