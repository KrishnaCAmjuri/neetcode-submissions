class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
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
        int nodeCountDuringTopologicalSort = 0;
        while (!bfsQueue.isEmpty()) {
            int node = bfsQueue.poll();
            nodeCountDuringTopologicalSort++;
            for (int neighbour: adjacencyList.get(node)) {
                inDegree[neighbour]--;
                if (inDegree[neighbour] == 0) {
                    bfsQueue.add(neighbour);
                }
            }
        }
        return nodeCountDuringTopologicalSort == numCourses; // This means it's a cycle
    }
}
