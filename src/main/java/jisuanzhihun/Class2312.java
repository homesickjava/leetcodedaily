package jisuanzhihun;

public class Class2312 {

    public static void main(String[] args) {
        int m = 3, n = 5, prices[][] = {{1,4,2},{2,2,7},{2,1,3}};
        System.out.println(sellingWood2(m, n, prices));
    }

    public static long sellingWood2(int m, int n, int[][] prices) {
        int[][] dp = new int[m + 1][n + 1];
        for (int[] k : prices)
            dp[k[0]][k[1]] = k[2];

        long f[][] = new long[m + 1][n + 1];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                f[i][j] = dp[i][j];
                for (int k = 1; k < j; k++) {
                    f[i][j] = Math.max(f[i][j], f[i][k] + f[i][j - k]);
                }
                for (int k = 1; k < i; k++) {
                    f[i][j] = Math.max(f[i][j], f[k][j] + f[i - k][j]);
                }
            }
        }
        return f[m][n];
    }

    public static long sellingWood(int m, int n, int[][] prices) {
        int[][] pr = new int[m + 1][n + 1];
        for (int[] k : prices)
            pr[k[0]][k[1]] = k[2];
        long[][] f = new long[m + 1][n + 1];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                f[i][j] = pr[i][j];
                for (int k = 1; k < i; k++) {
                    f[i][j] = Math.max(f[i][j], f[i - k][j] + f[k][j]);
                }
                for (int k = 0; k < j; k++) {
                    f[i][j] = Math.max(f[i][j], f[i][j - k] + f[i][k]);
                }
            }
        }
        return f[m][n];
    }

}
