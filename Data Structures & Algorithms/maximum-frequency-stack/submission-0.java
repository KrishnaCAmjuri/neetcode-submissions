class FreqStack {
    PriorityQueue<int[]> priorityQueue;
    Map<Integer, Integer> frequencyMap;
    int counter;

    public FreqStack() {
        priorityQueue =
                new PriorityQueue<>((a,b) ->
                        (a[0] != b[0]) ? Integer.compare(b[0],a[0]) : Integer.compare(b[1],a[1]));
        frequencyMap = new HashMap<>();
        counter = 0;
    }

    public void push(int val) {
        frequencyMap.put(val, frequencyMap.getOrDefault(val, 0)+1);
        priorityQueue.offer(new int[]{frequencyMap.get(val), counter++, val});
    }

    public int pop() {
        int[] res = priorityQueue.poll();
        int val = res[2];
        frequencyMap.put(val, frequencyMap.get(val)-1);
        return val;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */