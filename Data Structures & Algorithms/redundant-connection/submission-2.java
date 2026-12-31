class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] indegree = new int[n+1]; // We know there are n+1 nodes because adding one edge turned it into cycle.
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adjacencyList.add(new ArrayList<>());
        }
        for (int[] edge: edges) {
            int u = edge[0], v = edge[1];
            adjacencyList.get(u).add(v);
            adjacencyList.get(v).add(u);
            indegree[u]++;
            indegree[v]++; // For nodes that are part of cycle, indegree will be > 1 due to duplication of edge.
        }
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i <= n; i++) { // Why are we starting from i = 1 instead of i = 0?
            if (indegree[i] == 1) {
                queue.offer(i);
            }
        }
        while (!queue.isEmpty()) {
            int node = queue.poll();
            indegree[node]--;
            for (int neighbour: adjacencyList.get(node)) {
                indegree[neighbour]--;
                if (indegree[neighbour] == 1) {
                    queue.offer(neighbour);
                }
            }
        }
        for (int i = edges.length-1; i >= 0; i--) {
            int u = edges[i][0], v = edges[i][1];
            if (indegree[u] == 2 && indegree[v] > 0) {
                return new int[]{u, v};
            }
        }
        return new int[0];
    }
}
