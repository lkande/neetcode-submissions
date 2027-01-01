class Solution {
    public boolean canPartition(int[] nums) {
        int n = nums.length;
        int sum = 0;
        for(int num : nums) {
            sum+= num;
        }
        if (sum%2 == 1) {
            return false;
        }
        int target = sum / 2;
        Boolean[][] memo = new Boolean[n][target+1];
        for (int i = 0; i < n; i++) {
            if (find(0, target, nums, memo)) {
                return true;
            }
        }
        return false;
    }

    boolean find(int p, int target, int[] nums, Boolean[][] memo) {
        if (target == 0) {
            return true;
        }
        if (target < 0 || p >= nums.length) {
            return false;
        }
        if (memo[p][target] != null) {
            return memo[p][target];
        }
        for (int i = p+1; i < nums.length; i++) {
            if (find(i, target - nums[i], nums, memo)) {
                memo[i][target] = true;
                return true;
            }
        }
        memo[p][target] = false;
        return false;
    }
}
