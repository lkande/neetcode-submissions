class Solution {
    public int numDecodings(String s) {
        Map<Integer, Integer> cache = new HashMap<>();
        cache.put(s.length(), 1);
        return dfs(0, s, cache);
    }

    int dfs(int i, String s, Map<Integer, Integer> cache) {
        if (cache.containsKey(i)) {
            return cache.get(i);
        }
        if (s.charAt(i) == '0') {
            return 0;
        }
        int res = dfs(i+1, s, cache);
        if (i< s.length()-1) {
            if (s.charAt(i) == '1' || (s.charAt(i) == '2' && s.charAt(i+1) <= '6')) {
                res += dfs(i+2, s, cache);
            }
        }
        cache.put(i, res);
        return res;
    }

}
