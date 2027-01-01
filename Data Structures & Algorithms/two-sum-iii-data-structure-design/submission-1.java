class TwoSum {
    Map<Integer, Integer> numCountMap;

    public TwoSum() {
        this.numCountMap = new HashMap<>();
    }
    
    public void add(int number) {
        numCountMap.put(number, numCountMap.getOrDefault(number, 0)+1);
    }
    
    public boolean find(int value) {
        for (int num: numCountMap.keySet()) {
            int keyToFind = value-num;
            if (keyToFind == num && numCountMap.get(num) > 1) {
                return true;
            }
            if (keyToFind != num && numCountMap.containsKey(keyToFind)) {
                return true; 
            }
        }
        return false;
    }
}
