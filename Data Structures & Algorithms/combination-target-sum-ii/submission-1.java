class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtrack(0, candidates, target, res, subset);
        return res;
    }

    void backtrack(int p, int[] can, int target, List<List<Integer>> res, List<Integer> subset) {
        if (target == 0) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if (target < 0 || p == can.length) {
            return;
        }
        target -= can[p];
        subset.add(can[p]);
        int prev = res.size();
        backtrack(p+1, can, target, res, subset);
        subset.remove(subset.size()-1);
        while(p+1 < can.length && can[p] == can[p+1]) {
            p++;
        }
        target += can[p];
        backtrack(p+1, can, target, res, subset);
    }
}
