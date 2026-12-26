class Solution {

    public int minCostClimbingStairs(int[] cost) {
        if (cost == null || cost.length < 2) {
            return 0;
        }
        int p1 = 0;
        int p2 = 0;
        for (int i = 2; i <= cost.length; i++) {
            int tmp = Math.min(p1 + cost[i-1], p2 + cost[i-2]);
            p2 = p1;
            p1 = tmp;
        }
        return p1;
    }

    /*public int minCostClimbingStairs(int[] cost) {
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
    }*/
}
