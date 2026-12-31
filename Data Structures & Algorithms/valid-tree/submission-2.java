class Solution {
    public boolean validTree(int n, int[][] edges) {
        // Edges make a valid tree if
        // 1. No disconnected graph
        // 2. No cycle
        // 3. No node should've two parents
        if (edges.length > n-1) {
            return false; // This means that a node has two parents
        }

        // Check if there's a cycle
        List<List<Integer>> adjacencyList = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int[] edge: edges) { // undirected graph
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        Set<Integer> visited = new HashSet<>();
        Queue<int[]> bfsQueue = new LinkedList<>();
        bfsQueue.offer(new int[]{0, -1}); // 0 is node, -1 is parent
        visited.add(0);

        while (!bfsQueue.isEmpty()) {
            int[] nodeParent = bfsQueue.poll();
            int node = nodeParent[0], parent = nodeParent[1];
            for (int neighbour: adjacencyList.get(node)) {
                if (neighbour == parent) {
                    continue; // Undirected graph will have two edges between parent and child. It means it will have one edge with parent and another with child.
                }
                if (visited.contains(neighbour)) {
                    return false; // If we are visiting the same node twice. That means, it's a cycle.
                }
                visited.add(neighbour);
                bfsQueue.offer(new int[]{neighbour, node}); // We are adding this neighbour node and parent pair in bfsQueue.
            }
        }

        // Number of visited nodes should be equal to size of number of nodes.
        // Why? For disconnected graphs, visited node list will not be same as number of nodes.
        // Because, there will be atleast one missing edge
        return visited.size() == n;
    }
}
