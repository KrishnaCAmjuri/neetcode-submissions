class Solution {
    public int climbStairs(int n) {
        if (n <= 1) {
            return 1;
        }
        int resultOne = 1;
        int resultTwo = 1;
        int temp = 0;
        for (int i = 2; i <= n; i++) {
            temp = resultOne + resultTwo;
            resultOne = resultTwo;
            resultTwo = temp;
        }
        return temp;
    }
}
