class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        if (nums == null || nums.length == 0) {
            return List.of(new ArrayList());
        }
        List<List<Integer>> res = new ArrayList();
        List<Integer> subset = new ArrayList();
        dfs(0, nums, res, subset);
        return res;
    }

    void dfs(int n, int[] nums, List<List<Integer>> res, List<Integer> subset) {
        if (n == nums.length) {
            res.add(new ArrayList<>(subset));
            return;
        }
        subset.add(nums[n]);
        dfs(n+1, nums, res, subset);
        subset.remove(subset.size()-1);
        dfs(n+1, nums, res, subset);
    }

/*    public List<List<Integer>> subsets(int[] nums) {
        if (nums == null || nums.length == 0) {
            return List.of(new ArrayList());
        }
        List<List<Integer>> res = new ArrayList();
        res.add(new ArrayList<>());
        for (int n : nums) {
            int l = res.size();
            for (int i = 0; i < l; i++) {
                List<Integer> nList = new ArrayList(res.get(i));
                nList.add(n);
                res.add(nList);
            }
        }
        return res;
    }*/
}
