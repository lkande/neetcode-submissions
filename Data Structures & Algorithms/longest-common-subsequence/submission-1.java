class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] memo = new int[text1.length()][text2.length()];
        for (int[] a : memo) {
            Arrays.fill(a, -1);
        }
        return dfs(0, 0, text1, text2, memo);
    }

    int dfs(int i1, int i2, String t1, String t2, int[][] memo) {
        if (i1 > t1.length()-1 || i2 > t2.length()-1) {
            return 0;
        }
        if (memo[i1][i2] != -1) {
            return memo[i1][i2];
        }
        int res = 0;
        for (int i = i1; i < t1.length(); i++) {
            for (int j = i2; j < t2.length(); j++) {
                if (t1.charAt(i) == t2.charAt(j)) {
                    res = Math.max(res, 1+dfs(i+1, j+1, t1, t2, memo));
                }
            }

        }
        memo[i1][i2] = res;
        return res;
    }
}
