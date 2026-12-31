class CountSquares {
    Map<List<Integer>, Integer> pointsCount = new HashMap<>();
    List<List<Integer>> pointsArray = new ArrayList<>();

    public CountSquares() {}

    public void add(int[] point) {
        List<Integer> pointList = Arrays.asList(point[0], point[1]);
        pointsCount.put(pointList, pointsCount.getOrDefault(pointList, 0) + 1);
        pointsArray.add(pointList);
    }

    public int count(int[] point) {
        int xVal = point[0];
        int yVal = point[1];

        int counter = 0;

        for (int i = 0; i < pointsArray.size(); i++) {
            List<Integer> eachPoint = pointsArray.get(i);
            int x2 = eachPoint.get(0);
            int y2 = eachPoint.get(1);
            if (Math.abs(yVal - y2) == Math.abs(xVal - x2) && xVal != x2 && yVal != y2) {
                // Diagonal found - Points for lines parallel to axis
                List<Integer> point1 = Arrays.asList(xVal, eachPoint.get(1));
                List<Integer> point2 = Arrays.asList(eachPoint.get(0), yVal);
                counter += pointsCount.getOrDefault(point1, 0) * pointsCount.getOrDefault(point2, 0);
            }
        }

        return counter;
    }
}
