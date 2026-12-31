class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean[] visited = new boolean[numCourses];
        Map<Integer, List<Integer>> courseMap = new HashMap<>();
        for (int[] node : prerequisites) {
            courseMap.computeIfAbsent(node[0], k -> new ArrayList<>()); 
            courseMap.get(node[0]).add(node[1]);
        }
        for (int c = 0; c < numCourses; c++) {
            if (!canFinish_dfs(visited, courseMap, c)) {
                return false;
            }
        }
        return true;
    }

    private boolean canFinish_dfs(
            boolean[] visited, Map<Integer, List<Integer>> courseMap, int c) {
        if (visited[c]) {
            return false; // Cycle detected
        }
        if (courseMap.getOrDefault(c, new ArrayList<>()).isEmpty()) {
            return true; // That means this doesn't have a pre-requisite.
        }
        visited[c] = true;
        List<Integer> preReq = courseMap.get(c);
        for (int i = 0; i < preReq.size(); i++) {
            if (!canFinish_dfs(visited, courseMap, preReq.get(i))) {
                return false;
            }
        }
        visited[c] = false;
        courseMap.put(c, new ArrayList<>());
        return true;
    }
}
