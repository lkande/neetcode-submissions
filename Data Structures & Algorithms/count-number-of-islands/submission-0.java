class Solution {
    public int numIslands(char[][] grid) {
        if (grid == null || grid.length == '0') {
            return 0;
        }
        int count = 0;
        int[][] vis = new int[grid.length][grid[0].length];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (vis[r][c] == 1 || grid[r][c] == '0') {
                    continue;
                } else {
                    traverse(r, c, grid, vis);
                    count++;
                }
            }
        }
        return count;
    }

    void traverse(int r, int c, char[][] grid, int[][] vis) {
        if (r < 0 || r > grid.length - 1 || c < 0 || c > grid[0].length - 1 || vis[r][c] == 1 || grid[r][c] == '0') {
            return;
        }
        vis[r][c] = 1;
        traverse(r, c+1, grid, vis);
        traverse(r+1, c, grid, vis);
        traverse(r, c-1, grid, vis);
        traverse(r-1, c, grid, vis);
    }
}
