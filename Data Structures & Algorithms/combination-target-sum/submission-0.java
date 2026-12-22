class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtrack(0, nums, target, 0, subset, res);
        return res;
    }

    void backtrack(int n, int[] nums, int target, int ssum, List<Integer> subset, List<List<Integer>> res) {
        if (ssum == target) {
            res.add(new ArrayList<>(subset));
            return;
        }
        if (ssum > target) {
            return;
        }
        for (int i = n; i < nums.length; i++) {
            ssum += nums[i];
            subset.add(nums[i]);
            backtrack(i, nums, target, ssum, subset, res);
            ssum -= nums[i];
            subset.remove(subset.size()-1);
        }
        
    }
}
