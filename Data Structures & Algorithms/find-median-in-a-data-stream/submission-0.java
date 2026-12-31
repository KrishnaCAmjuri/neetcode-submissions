class MedianFinder {

    List<Integer> integerList;

    public MedianFinder() {
        integerList = new ArrayList<>();
    }

    public void addNum(int num) {
        integerList.add(num);
    }

    public double findMedian() {
        integerList.sort(Comparator.naturalOrder());
        if (integerList.size() % 2 == 0) {
            return (double) (integerList.get(integerList.size() / 2) + integerList.get(integerList.size() / 2 - 1)) / 2;
        } else {
            return integerList.get(integerList.size()/2);
        }
    }
}
