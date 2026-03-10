package august.daily;

import java.math.BigDecimal;

public class Class799 {

    public static void main(String[] args) {
        System.out.println(champagneTower(25,6,1));
    }

    public static double champagneTower(int poured, int query_row, int query_glass) {
        double [][]f = new double[query_row + 10][query_row + 10];
        f[0][0] = poured;
        for (int i = 0; i <= query_row; i++) {
            for (int j = 0; j <= query_glass; j++) {
                if (f[i][j] <= 1) continue;
                f[i+1][j] += (f[i][j] - 1) / 2;
                f[i+1][j+1] += (f[i][j] - 1) / 2;
            }
        }
        return Math.min(f[query_row][query_glass], 1);
    }

    public static double champagneTower2(int poured, int query_row, int query_glass) {
        if (poured == 0)
            return 0.0d;
        int row = query_row + 1;
        int totalGlass = getTotalGlass(row - 1);
        int rest = poured - totalGlass;
        if (rest == 0) {
            return 0.0d;
        }
        int divInRow = (row - 1) * 2;
        BigDecimal startV = new BigDecimal(1).divide(new BigDecimal(divInRow), 5, BigDecimal.ROUND_HALF_UP);
        startV.setScale(5);
        double start = startV.doubleValue();
        double mid = startV.multiply(new BigDecimal(2)).doubleValue();
        if (rest - 1 > 0) {
            start *= (rest - 1);
            mid *= (rest - 1);
        }
        if (query_glass == 0 || query_glass == row - 1) {
            return start > 1 ? 1.0d : start;
        } else {
            return mid > 1 ? 1.0d : mid;
        }
    }

    public static int getTotalGlass(int n) {
        if (n == 1) {
            return 1;
        }
        return n + getTotalGlass(n - 1);
    }

}
