class Solution {
    public void solve(char[][] board) {
        if (board == null || board.length == 0 || board[0].length == 0) {
            return;
        }

        int m = board.length;
        int n = board[0].length;

        for (int r = 0; r < m; r++) {
            if (board[r][0] == 'O') dfs(r, 0, board);
            if (board[r][n - 1] == 'O') dfs(r, n - 1, board);
        }

        for (int c = 0; c < n; c++) {
            if (board[0][c] == 'O') dfs(0, c, board);
            if (board[m - 1][c] == 'O') dfs(m - 1, c, board);
        }

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (board[r][c] == 'O') {
                    board[r][c] = 'X';
                } else if (board[r][c] == '#') {
                    board[r][c] = 'O';
                }
            }
        }
    }

    int[][] dirs = {{0,-1},{-1,0},{0,1},{1,0}};

    void dfs(int r, int c, char[][] board) {
        board[r][c] = '#';
        for (int[] dir : dirs) {
            int nr = r + dir[0];
            int nc = c + dir[1];
            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length && board[nr][nc] == 'O') {
                dfs(nr, nc, board);
            }
        }
    }
}