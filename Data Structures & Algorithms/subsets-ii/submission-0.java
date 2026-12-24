class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtrack(0, nums, res, subset);
        return res;
    }

    void backtrack(int p, int[] can, List<List<Integer>> res, List<Integer> subset) {
        if (p == can.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(can[p]);
        int prev = res.size();
        backtrack(p+1, can, res, subset);
        subset.remove(subset.size()-1);
        while(p+1 < can.length && can[p] == can[p+1]) {
            p++;
        }
        backtrack(p+1, can, res, subset);
    }
}
