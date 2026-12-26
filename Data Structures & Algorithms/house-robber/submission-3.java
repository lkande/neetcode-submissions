class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        if (nums.length == 1) {
            return nums[0];
        }
        int n = nums.length;

        int p1 = nums[0];
        int p2 = Math.max(nums[1], nums[0]);

        for (int i = 2; i < n; i++) {
            int tmp = Math.max(p1 + nums[i], p2);;
            p1 = p2;
            p2 = tmp;
        }
        return p2;

       // return dfs(0, nums);
    }

/*    int dfs(int n, int[] nums) {
        if (n >= nums.length) {
            return 0;
        }
        return Math.max(dfs(n+2, nums) + nums[n], dfs(n+1, nums));
    }*/
}
