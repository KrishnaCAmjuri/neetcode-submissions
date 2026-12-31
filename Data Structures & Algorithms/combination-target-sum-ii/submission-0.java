class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<Integer> current = new ArrayList<>();
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates); // to ensure that we don't pick duplicate numbers.
        backtrackForCombinationSum2(candidates, target, current, res, 0);
        return res;
    }

    private void backtrackForCombinationSum2(int[] candidates, int target, List<Integer> cur, List<List<Integer>> result, int i) {
        if (target == 0) {
            result.add(new ArrayList<>(cur));
            return;
        }
        if (target < 0 || i == candidates.length) {
            return;
        }
        cur.add(candidates[i]);
        backtrackForCombinationSum2(candidates, target - candidates[i], cur, result, i+1);
        cur.remove(cur.size()-1);
        while (i+1 < candidates.length && candidates[i] == candidates[i+1]) {
            i++;
        }
        backtrackForCombinationSum2(candidates, target, cur, result, i+1);
    }
}
