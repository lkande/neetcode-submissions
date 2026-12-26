class Solution {
    public int rob(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }
        if (nums.length <= 3) {
            int max = 0;
            for (int num : nums) {
                max = Math.max(max, num);
            }
            return max;
        }
        int n = nums.length;

        int p1 = nums[0];
        int p2 = Math.max(nums[1], nums[0]);

        for (int i = 2; i < n-1; i++) {
            int tmp = Math.max(p1 + nums[i], p2);;
            p1 = p2;
            p2 = tmp;
        }
        int max1 = p2;
        p1 = nums[1];
        p2 = Math.max(nums[1], nums[2]);

        for (int i = 3; i < n; i++) {
            int tmp = Math.max(p1 + nums[i], p2);;
            p1 = p2;
            p2 = tmp;
        }
        return Math.max(max1, p2);

       // return dfs(0, nums);
    }
}