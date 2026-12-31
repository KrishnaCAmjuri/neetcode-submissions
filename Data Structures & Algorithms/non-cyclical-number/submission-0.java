class Solution {
    public boolean isHappy(int n) {
        return isHappy(n, new HashSet<Integer>());
    }

    public boolean isHappy(int n, HashSet<Integer> hashSet) {
        if (hashSet.contains(n)) {
            return false;
        }
        hashSet.add(n);
        List<Integer> nums = getDigits(n);
        int currentNum = 0;
        for (int num: nums) {
            currentNum += (num * num);
        }
        if (currentNum == 1) {
            return true;
        } else {
            return isHappy(currentNum, hashSet);
        }
    }

    public List<Integer> getDigits(int num) {
        List<Integer> nums = new ArrayList<>();
        while (num != 0) {
            int digit = num % 10;
            num = num / 10;
            nums.add(digit);
        }
        return nums;
    }
}
