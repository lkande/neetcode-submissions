class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        if (heights == null || heights.length == 0 || heights[0].length == 0) {
            return Collections.emptyList();
        }
        int hr = heights.length;
        int hc = heights[0].length;
        boolean[][] pc = new boolean[hr][hc];
        boolean[][] at = new boolean[hr][hc];
        for (int c = 0; c < hc; c++) {
            pc[0][c] = true;
            dfs(0, c, pc, heights);
        }
        for (int r = 0; r < hr; r++) {
            pc[r][0] = true;
            dfs(r, 0, pc, heights);
        }
        for (int c = 0; c < hc; c++) {
            at[hr-1][c] = true;
            dfs(hr-1, c, at, heights);
        }
        for (int r = 0; r < hr; r++) {
            at[r][hc-1] = true;
            dfs(r, hc-1, at, heights);
        }
        List<List<Integer>> res = new ArrayList<>();
        for (int r = 0; r < hr; r++) {
            for (int c = 0; c < hc; c++) {
                if (at[r][c] && pc[r][c]) {
                    res.add(List.of(r, c));
                }
            }
        }
        return res;
    }

    int [][] dirs = {{0,-1},{-1,0},{0,1},{1,0}};

    void dfs(int r, int c, boolean[][] ocean, int[][] heights) {
        for (int[] dir : dirs) {
            int nr = r+dir[0];
            int nc = c+dir[1];
            if (nr < 0 || nr > heights.length - 1 || nc < 0 || nc > heights[0].length - 1 || heights[nr][nc] < heights[r][c] || ocean[nr][nc]) {
                continue;
            }
            ocean[nr][nc] = true;
            dfs(nr, nc, ocean, heights);
        }
    }
}
