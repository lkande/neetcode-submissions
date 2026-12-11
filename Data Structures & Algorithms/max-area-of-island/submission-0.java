class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }
        int max = 0;
        int[][] vis = new int[grid.length][grid[0].length];
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (vis[r][c] == 1 || grid[r][c] == 0) {
                    continue;
                } else {
                    int[] res = new int[1];
                    traverse(r, c, grid, vis, res);
                    max = Math.max(max, res[0]);
                }
            }
        }
        return max;
    }

    void traverse(int r, int c, int[][] grid, int[][] vis, int[] res) {
        if (r < 0 || r > grid.length - 1 || c < 0 || c > grid[0].length - 1 || vis[r][c] == 1 || grid[r][c] == 0) {
            return;
        }
        vis[r][c] = 1;
        res[0]++;
        traverse(r, c+1, grid, vis, res);
        traverse(r+1, c, grid, vis, res);
        traverse(r, c-1, grid, vis, res);
        traverse(r-1, c, grid, vis, res);
    }
}
