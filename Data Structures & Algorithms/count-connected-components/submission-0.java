class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        boolean[] visited = new boolean[n];
        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            adjacencyList.get(edges[i][0]).add(edges[i][1]);
            adjacencyList.get(edges[i][1]).add(edges[i][0]);
        }
        int result = 0;
        for (int node = 0; node < n; node++) {
            if (!visited[node]) {
                Queue<Integer> bfsQueue = new LinkedList<>();
                bfsQueue.offer(node);
                visited[node] = true;
                while (!bfsQueue.isEmpty()) {
                    int current = bfsQueue.poll();
                    List<Integer> adjNodes = adjacencyList.get(current);
                    for (int adjNode: adjNodes) {
                        if (!visited[adjNode]) {
                            bfsQueue.offer(adjNode);
                            visited[adjNode] = true;
                        }
                    }
                }
                result++;
            }
        }
        return result;
    }
}
