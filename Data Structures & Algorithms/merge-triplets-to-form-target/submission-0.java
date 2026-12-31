class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        boolean canMatchFirstIndex = false, canMatchSecondIndex = false, canMatchThirdIndex = false;
        for (int[] eachTriplet: triplets) {
            if (!(eachTriplet[0] > target[0] || eachTriplet[1] > target[1] || eachTriplet[2] > target[2])) {
                if (eachTriplet[0] == target[0]) {
                    canMatchFirstIndex = true;
                }
                if (eachTriplet[1] == target[1]) {
                    canMatchSecondIndex = true;
                }
                if (eachTriplet[2] == target[2]) {
                    canMatchThirdIndex = true;
                }
            }
        }
        return canMatchFirstIndex && canMatchSecondIndex && canMatchThirdIndex;
    }
}
