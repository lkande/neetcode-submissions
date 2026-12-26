class Solution {

    public int minCostClimbingStairs(int[] cost) {
        if (cost == null || cost.length == 0) {
            return 0;
        }
        int[] cache = new int[cost.length];
        Arrays.fill(cache, -1);
        return Math.min(dfs(cost, 0, cache), dfs(cost, 1, cache));
    }

    int dfs(int[] cost, int pos, int[] cache) {
        if (pos >= cost.length) {
            return 0;
        }
        if (cache[pos] != -1) {
            return cache[pos];
        }
        cache[pos] = cost[pos] + Math.min(dfs(cost, pos+1, cache), dfs(cost, pos+2, cache));
        return cache[pos];
    }
}
