class Solution {
    public int coinChange(int[] coins, int amount) {
        Map<Integer, Integer> cache = new HashMap<>();
        cache.put(0, 0);
        int res = dfs(coins, amount, cache);
        return res >= 1000000000 ? -1 : res;
    }

    int dfs(int[] coins, int amount, Map<Integer, Integer> cache) {
        if (cache.containsKey(amount)) {
            return cache.get(amount);
        }
        int res = 1000000000;
        for (int coin : coins) {
            if (amount - coin >= 0) { 
                res = Math.min(res, 1 + dfs(coins, amount - coin, cache));
            }
        }
        cache.put(amount, res);
        return res;
    }

}
