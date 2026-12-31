class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> adjacencyMap = new HashMap<>();
        for (List<String> ticket: tickets) {
            String src = ticket.get(0);
            String dst = ticket.get(1);
            adjacencyMap.computeIfAbsent(src, s -> new PriorityQueue<>()).offer(dst); // sorted while adding
        }

        List<String> result = new ArrayList<>();
        findItinerary_hierholzersAlgorithm_dfs(adjacencyMap, "JFK", result); // src 'JFK' is constant

        Collections.reverse(result); // Since result contains nodes in reverse order, we will reverse result array.
        return result;
    }

    private void findItinerary_hierholzersAlgorithm_dfs(
            Map<String, PriorityQueue<String>> adj, String src, List<String> res) {
        PriorityQueue<String> priorityQueue = adj.get(src);
        while (priorityQueue != null && !priorityQueue.isEmpty()) {
            // Remove destination and apply the DFS for each node in the increasing order
            String dst = priorityQueue.poll();
            // This way, we add node to result when we reach end of the method stack.
            // At the end, we are going to get a list of nodes in reverse order.
            findItinerary_hierholzersAlgorithm_dfs(adj, dst, res);
        }
        res.add(src);
    }
}
