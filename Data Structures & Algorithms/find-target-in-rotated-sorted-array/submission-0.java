class Solution {
    public int search(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return -1;
        }
        int rots = findRotations(nums);
        int start = 0;
        int end = nums.length-1;
        while (start < end) {
            int mid = (start + end)/2;
            int i = (mid + rots) % (nums.length-1);
            if (nums[i] > target) {
                end = mid - 1;
            } else if (nums[i] < target) {
                start = mid + 1;
            } else {
                return mid+rots;
            }
        }
        return -1;
    }

    int findRotations(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            if (nums[i-1] > nums[i]) {
                return i;
            }
        }
        return 0;
    }
}
