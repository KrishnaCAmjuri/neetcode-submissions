class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(((Comparator<Integer>) (o1, o2) -> {
            int[] point1 = points[o1];
            double point1DistFromOrigin = Math.sqrt((point1[0] * point1[0] + point1[1] * point1[1]));
            int[] point2 = points[o2];
            double point2DistFromOrigin = Math.sqrt((point2[0] * point2[0] + point2[1] * point2[1]));
            return Double.compare(point1DistFromOrigin, point2DistFromOrigin);
        }).reversed());
        for (int i = 0; i < points.length; i++) {
            maxHeap.offer(i);
            while (maxHeap.size() > k) {
                // Remove max value from this. That means we need to hae
                maxHeap.poll();
            }
        }
        int[][] result = new int[k][2];
        int counter = 0;
        while (!maxHeap.isEmpty()) {
            int[] point = points[maxHeap.poll()];
            result[counter] = point;
            counter++;
        }
        return result;
    }
}
