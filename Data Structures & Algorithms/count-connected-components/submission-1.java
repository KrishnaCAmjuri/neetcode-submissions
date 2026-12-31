class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }
        for (int[] edge: edges) {
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }
        boolean[] visited = new boolean[n];
        int result = 0;
        for (int node = 0; node < n; node++) {
            if (!visited[node]) {
                dfs_for_countComponents(adjacencyList, visited, node);
                result++;
            }
        }
        return result;
    }

    private void dfs_for_countComponents(List<List<Integer>> adjancencyList, boolean[] visited, int node) {
        visited[node] = true;
        List<Integer> adjacentNodes = adjancencyList.get(node);
        for (Integer adjNode: adjacentNodes) {
            if (!visited[adjNode]) {
                dfs_for_countComponents(adjancencyList, visited, adjNode);
            }
        }
    }

}
