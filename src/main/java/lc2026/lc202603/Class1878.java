package lc2026.lc202603;

import java.util.*;

public class Class1878 {

    public static void main(String[] args) {
        int [][]grid = {{20,17,9,13,5,2,9,1,5},{14,9,9,9,16,18,3,4,12},{18,15,10,20,19,20,15,12,11},{19,16,19,18,8,13,15,14,11},{4,19,5,2,19,17,7,2,2}};
        int arr[] = getBiggestThree(grid);
        for (int k : arr)
            System.out.println(k);
    }

    public static int[] getBiggestThree(int[][] grid) {
        int N = grid.length, M = grid[0].length;
        Set<Integer> set = new TreeSet<>(Comparator.reverseOrder());
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                set.add(grid[i][j]);
                int k = i, t = j;
                int sqare = 1;
                int leftDown = 0, rightDown = 0, down = 0, sum = 0;
                while (k + sqare * 2 < N && t + sqare < M && t - sqare >= 0) {
                    leftDown += grid[k + sqare][t - sqare];
                    rightDown += grid[k + sqare][t + sqare];
                    down = grid[k + sqare * 2][t];
                    sum = grid[i][j] + leftDown + rightDown + down;
                    int p = k + sqare, m = 1, l = t - sqare, r = t + sqare;
                    while (p + m < k + sqare * 2) {
                        sum += grid[p + m][l + m];
                        sum += grid[p + m][r - m];
                        m++;
                    }
                    set.add(sum);
                    sqare++;
                }
            }
        }
        int len = Math.min(3, set.size());
        int res[] = new int[len];
        Iterator<Integer> it = set.iterator();
        for (int i = 0; i < len; i++) {
            res[i] = it.next();
        }
        return res;
    }
}
