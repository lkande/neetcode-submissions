class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>();
        for( String str : wordDict) {
            dict.add(str);
        }
        Boolean[] memo = new Boolean[s.length()];
        return dfs(0, s, dict, memo);
    }
    
    boolean dfs(int p, String s, Set<String> dict, Boolean[] memo) {
        if (p == s.length()) {
            return true;
        }
        if (memo[p] != null) {
            return memo[p];
        }
        for(int i = p; i < s.length(); i++) {
            String sub = s.substring(p,i+1);
            if (dict.contains(sub)) {
                if (dfs(i+1, s, dict, memo)) {
                    memo[i] = true;
                    return true;
                }
            }
        }
        memo[p] = false;
        return false;
    }
}
