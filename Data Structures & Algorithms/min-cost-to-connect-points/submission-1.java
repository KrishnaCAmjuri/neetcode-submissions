class Solution {
    public int minCostConnectPoints(int[][] points) {
        int N = points.length, node = 0;
        int[] dist = new int[N];
        boolean[] visited = new boolean[N];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int edges = 0, result = 0;
        while (edges < N-1) {
            visited[node] = true;
            int nextNode = -1;
            for (int i = 0; i < N; i++) {
                if (visited[i]) {
                    continue;
                }
                int curDist = Math.abs(points[i][0] - points[node][0]) + Math.abs(points[i][1] - points[node][1]);
                dist[i] = Math.min(dist[i], curDist);
                if (nextNode == -1 || dist[i] < dist[nextNode]) {
                    nextNode = i;
                }
            }
            result += dist[nextNode];
            node = nextNode;
            edges++;
        }
        return result;
    }
}
