class Solution {
    public List<String> generateParenthesis(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }
        List<String> res = new ArrayList<>();
        StringBuilder perm = new StringBuilder();
        backtrack(n, 0, 0, perm, res);
        return res;
    }

    void backtrack(int n, int open, int close, StringBuilder perm, List<String> res) {
        if (open == close && open == n) {
            res.add(perm.toString());
            return;
        }

        if (open < n) {
            perm.append("(");
            backtrack(n, open+1, close, perm, res);
            perm.deleteCharAt(perm.length() - 1);
        }

        if (close < open) {
            perm.append(")");
            backtrack(n, open, close+1, perm, res);
            perm.deleteCharAt(perm.length() - 1);
        }
    }
}
