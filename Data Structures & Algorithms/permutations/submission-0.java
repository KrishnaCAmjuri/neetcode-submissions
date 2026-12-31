class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        result.add(new ArrayList<>());
        for (int num: nums) {
            List<List<Integer>> newResult = new ArrayList<>();
            for (List<Integer> each: result) {
                for (int i = 0; i <= each.size(); i++) {
                    List<Integer> newArr = new ArrayList<>(each);
                    newArr.add(i, num);
                    newResult.add(newArr);
                }
            }
            result = newResult;
        }
        return result;
    }
}
