class Solution {
    public int lengthOfLIS(int[] nums) {
        int res = 1;
        int[] mem = new int[nums.length];
        Arrays.fill(mem, -1);
        for (int i = 0; i < nums.length; i++) {
            res = Math.max(LIS(i, nums, mem), res);
        }
        return res;
    }

    int LIS(int p, int[] nums, int[] mem) {
        if (p == nums.length-1) {
            return 1;
        }
        if (mem[p] != -1) {
            return mem[p];
        }
        int res = 1;
        for (int i = p+1; i < nums.length; i++) {
            if (nums[p] < nums[i]) {
                res = Math.max(1+LIS(i, nums, mem), res);
            }
        }
        mem[p] = res;
        return res;
    }
}
