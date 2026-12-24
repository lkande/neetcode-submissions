class Solution {
    public List<List<Integer>> permute(int[] nums) {
        if (nums == null || nums.length == 0) {
            return new ArrayList<>();
        }
        boolean[] vis = new boolean[nums.length];
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> perm = new ArrayList<>();
        backtrack(nums, vis, perm, res);
        return res;
    }

    void backtrack(int[] nums, boolean[] vis, List<Integer> perm, List<List<Integer>> res) {
        if (perm.size() == nums.length) {
            res.add(new ArrayList<>(perm));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (!vis[i]) {
                vis[i] = true;
                perm.add(nums[i]);
                backtrack(nums, vis, perm, res);
                perm.remove(perm.size() - 1);
                vis[i] = false;
            }
        }
    }
}
