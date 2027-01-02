class Solution {
    public int uniquePaths(int m, int n) {
        if (m == 1 || n == 1) {
            return 1;
        }
        int[][] mn = new int[m][n];
        mn[0][0] = 0;
        mn[0][1] = 1;
        mn[1][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i + j <= 1) {
                    continue;
                }
                int top = j-1 >= 0 && j-1 < n ? mn[i][j-1] : 0;
                int left = i-1 >= 0 && i-1 < m ? mn[i-1][j] : 0;
                mn[i][j] = top + left;
            }
        }
        return mn[m-1][n-1];
    }
}
