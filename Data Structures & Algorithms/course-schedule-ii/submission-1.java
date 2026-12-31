class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] inDegree = new int[numCourses];
        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            adjacencyList.add(new ArrayList<>());
        }
        for (int[] pre: prerequisites) {
            adjacencyList.get(pre[0]).add(pre[1]);
            inDegree[pre[1]] += 1;
        }
        Queue<Integer> bfsQueue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) {
            if (inDegree[i] == 0) {
                bfsQueue.add(i);
            }
        }
        List<Integer> topologicallySortedNodes = new ArrayList<>();
        while (!bfsQueue.isEmpty()) {
            int node = bfsQueue.poll();
            topologicallySortedNodes.add(0,node);
            for (int neighbour: adjacencyList.get(node)) {
                inDegree[neighbour]--;
                if (inDegree[neighbour] == 0) {
                    bfsQueue.add(neighbour);
                }
            }
        }
        if (topologicallySortedNodes.size() == numCourses) {
            int[] result = new int[topologicallySortedNodes.size()];
            for (int i = 0; i < topologicallySortedNodes.size(); i++) {
                result[i] = topologicallySortedNodes.get(i);
            }
            return result;
        }
        return new int[]{};
    }
}
