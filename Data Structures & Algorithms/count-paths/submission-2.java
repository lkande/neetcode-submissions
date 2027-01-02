class Solution {
    public int uniquePaths(int m, int n) {
        if (m == 1 || n == 1) {
            return 1;
        }
        int[][] mn = new int[m+1][n+1];
        mn[1][1] = 1;
//        mn[0][1] = 1;
//        mn[1][0] = 1;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
 //               if (i + j <= 1) {
 //                   continue;
 //               }
                int top = j-1 >= 0 && j-1 < n ? mn[i][j-1] : 0;
                int left = i-1 >= 0 && i-1 < m ? mn[i-1][j] : 0;
                mn[i][j] += mn[i][j-1] + mn[i-1][j];
            }
        }
        return mn[m][n];
    }
}
