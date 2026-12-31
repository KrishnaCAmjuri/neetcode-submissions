class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        // Using djikstra's shortest path algorithm
        Map<Integer, List<int[]>> edgesMap = new HashMap<>(); // Contains map of node to list of edges.
        for (int[] time: times) {
            if (!edgesMap.containsKey(time[0])) {
                edgesMap.put(time[0], new ArrayList<>());
            }
            edgesMap.get(time[0]).add(new int[]{time[1], time[2]});
        }
        // Min heap where we store nodes according to their distance from k
        PriorityQueue<int[]> bfsMinHeap = new PriorityQueue<>(Comparator.comparing(a -> a[0]));
        bfsMinHeap.offer(new int[]{0, k});
        Set<Integer> visited = new HashSet<>();
        int t = 0;
        while (!bfsMinHeap.isEmpty()) {
            int[] current = bfsMinHeap.poll();
            int timeVal = current[0], nodeVal = current[1];
            if (visited.contains(nodeVal)) {
                // If a node is already visited, don't visit again.
                continue;
            }
            visited.add(nodeVal);
            // Storing current timeVal here. At the end of visiting all nodes, the node that's at optimal farthest
            // point will be visited last. In that case, t will be set to optimal distance of that node from k.  
            t = timeVal;
            if (edgesMap.containsKey(nodeVal)) {
                for (int[] neighbour: edgesMap.get(nodeVal)) { 
                    // Go through neighbours and add each node along with distance from k.
                    int neighbourNode = neighbour[0], neighbourTimeVal = neighbour[1];
                    if (!visited.contains(neighbourNode)) {
                        // Considering that this is min heap, the node that's at least distance from k will be visited first.
                        bfsMinHeap.offer(new int[]{neighbourTimeVal + t, neighbourNode});
                    }
                }
            }
        }
        // If visited.size() != n, then that means it's a disconnected graph. In that case, we return -1
        return visited.size() == n ? t : -1;
    }
}
