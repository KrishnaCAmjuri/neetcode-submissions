class Solution {
    public int minCostConnectPoints(int[][] points) {
        int N = points.length;
        Map<Integer, List<int[]>> adjacencyMap = new HashMap<>();
        for (int i = 0; i < N; i++) {
            int x1 = points[i][0];
            int y1 = points[i][1];
            for (int j = i+1; j < N; j++) { // Prepare adjacency map for all nodes with each node having all nodes as neighbour
                int x2 = points[j][0];
                int y2 = points[j][1];
                int distance = Math.abs(x1 - x2) + Math.abs(y1 - y2);
                adjacencyMap.computeIfAbsent(i, integer -> new ArrayList<>()).add(new int[]{distance, j});
                adjacencyMap.computeIfAbsent(j, integer -> new ArrayList<>()).add(new int[]{distance, i});
            }
        }

        int result = 0;
        Set<Integer> visited = new HashSet<>();
        PriorityQueue<int[]> minH = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        minH.offer(new int[]{0, 0}); // Offer 0th index to heap.
        while (visited.size() < N) {
            int[] curr = minH.poll();
            int cost = curr[0];
            int i = curr[1];
            if (visited.contains(i)) { // Visiting each node only once.
                continue;
            }
            result += cost;
            visited.add(i);
            for (int[] neighbour: adjacencyMap.getOrDefault(i, Collections.emptyList())) {
                int neighbourCost = neighbour[0];
                int neighbourIndex = neighbour[1];
                if (!visited.contains(neighbourIndex)) {
                    // Adding each neighbour to min heap as per cost.
                    // Nodes with minimum cost will get pulled first
                    // If the node is already visited, we don't process and go through other nodes in heap
                    minH.offer(new int[]{neighbourCost, neighbourIndex});
                }
            }
        }

        return result;
    }
}
