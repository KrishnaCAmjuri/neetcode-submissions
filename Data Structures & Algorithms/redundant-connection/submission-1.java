class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int[] result = new int[2];
        int n = edges.length;
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adjacencyList.add(new ArrayList<>());
        }
        for (int[] edge: edges) {
            int u = edge[0], v = edge[1];
            adjacencyList.get(u).add(v);
            adjacencyList.get(v).add(u);
            if (bfsMethod_for_findRedundantConnection(adjacencyList, u, n)) {
                return edge;
            };
        }
        return result;
    }

    private static boolean bfsMethod_for_findRedundantConnection(List<List<Integer>> adjacencyList, int node, int numNodes) {
        boolean[] visit = new boolean[numNodes + 1];
        Queue<int[]> bfsQueue = new LinkedList<>();
        bfsQueue.offer(new int[]{-1, node});
        while (!bfsQueue.isEmpty()) {
            int[] parentNodePair = bfsQueue.poll();
            int parent = parentNodePair[0];
            int curr = parentNodePair[1];
            if (visit[curr]) {
                return true;
            }
            visit[curr] = true;
            for (int neighbour: adjacencyList.get(curr)) {
                if (neighbour == parent) {
                    continue;
                }
                bfsQueue.offer(new int[]{curr, neighbour});
            }
        }
        return false;
    }
}
