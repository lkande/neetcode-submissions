class Solution {
    public boolean exist(char[][] board, String word) {
        if (board == null || board.length == 0) {
            return false;
        }
        if (word.isEmpty()) {
            return true;
        }
        boolean[][] vis = new boolean[board.length][board[0].length];
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (dfs(0, r, c, board, word, vis)) {
                    return true;
                }
            }
        }
        return false;
    }

    int[][] dirs = {{0,-1}, {-1,0}, {0,1}, {1,0}};

    boolean dfs(int p, int r, int c, char[][] b, String w, boolean[][] vis) {
        if (r < 0 || r > b.length-1 || c < 0 || c > b[0].length-1 || vis[r][c] || b[r][c] != w.charAt(p)) {
            return false;
        }
        if (p == w.length()-1) {
            return true;
        }
        vis[r][c] = true;
        for (int[] dir : dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (dfs(p+1, nr, nc, b, w, vis)) {
                return true;
            }                
        }
        vis[r][c] = false;
        return false;
    }
}
