class Solution {
    public void islandsAndTreasure(int[][] grid) {
        if (grid == null) {
            return;
        }
        Queue<int[]> queue = new ArrayDeque<>();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 0) {
                    queue.offer(new int[]{i, j, 0});
                }
            }
        }
        if (queue.size() == 0) {
            return;
        }
        while (!queue.isEmpty()) {
            int[] rc = queue.poll();
            int r = rc[0];
            int c = rc[1];
            int dist = rc[2];
            bfs(grid, r, c-1, dist, queue);
            bfs(grid, r-1, c, dist, queue);
            bfs(grid, r, c+1, dist, queue);
            bfs(grid, r+1, c, dist, queue);
        }
    }
    void bfs(int[][] grid, int r, int c, int dist, Queue<int[]> queue) {
        if (r < 0 || c < 0 || r > grid.length - 1 || c > grid[0].length - 1 || grid[r][c] != 2147483647) {
            return;
        }
        queue.offer(new int[]{r, c, dist+1});
        grid[r][c] = dist+1;
    }

}
