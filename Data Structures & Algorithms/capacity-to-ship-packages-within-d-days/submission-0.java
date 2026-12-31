class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0, right = 0;
        for (int w: weights) {
            left = Math.max(left, w);
            right += w;
        }
        int result = right;
        while (left <= right) {
            int cap = (left + right) / 2;
            if (canShip(weights, days, cap)) {
                result = Math.min(result, cap);
                right = cap-1;
            } else {
                left = cap+1;
            }
        }
        return result;
    }

    private boolean canShip(int[] weights, int days, int cap) {
        int ships = 1, currCap = cap;
        for (int w: weights) {
            if (currCap - w < 0) {
                ships++;
                if (ships > days) {
                    return false;
                }
                currCap = cap;
            }
            currCap -= w;
        }
        return true;
    }
}