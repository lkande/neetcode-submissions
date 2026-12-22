class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtrack(0, nums, target, subset, res);
        return res;
    }

    void backtrack(int n, int[] nums, int target, List<Integer> subset, List<List<Integer>> res) {
        if (0 == target) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if (0 > target) {
            return;
        }
        for (int i = n; i < nums.length; i++) {
            target -= nums[i];
            subset.add(nums[i]);
            backtrack(i, nums, target, subset, res);
            target += nums[i];
            subset.remove(subset.size()-1);
        }
        
    }
}
