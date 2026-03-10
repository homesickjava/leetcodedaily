package nov.weekly;


public class DW11262 {

    public static void main(String[] args) {
        int [][]grid = new int[][]{{0,1,1},{1,0,1},{0,0,1}};
        int [][]ans = onesMinusZeros(grid);
        System.out.println(ans);
    }

    public static int[][] onesMinusZeros(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] diff = new int[n][m];
        int [][]row = new int[n][2];
        int [][]col = new int[m][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                row[i][grid[i][j]]++;
                col[j][grid[i][j]]++;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                diff[i][j] = row[i][1] + col[j][1] - row[i][0] - col[j][0];
            }
        }
        return diff;
    }

    public int[][] onesMinusZeros2(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        //在[i][j]位置i行，j列1的个数
        int[][][] dp = new int[n][m][2];
        int[][] ans = new int[n][m];
        boolean[][] visited = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                dp[i][j][0] = dp[i - 1][j][0] + grid[i][j] == 1 ? 1 : 0;
                dp[i][j][1] = dp[i][j - 1][1] + grid[i][j] == 1 ? 1 : 0;
            }
        }
        return ans;
    }


}
