package lc2026.lc202603;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Class3567 {

    public static void main(String[] args) {
        int [][]grid = new int[][]{{0,0,0,0,0,0,0,0,0,0},{0,0,0,0,0,0,0,0,0,0}};
        int k = 2;
        int ans[][] = minAbsDiff(grid,k);
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans[i].length; j++) {
                System.out.println(ans[i][j]);
            }
        }
    }

    public static int[][] minAbsDiff(int[][] grid, int k) {
        int N = grid.length, M = grid[0].length;
        int[][] ans = new int[N - k + 1][M - k + 1];
        if (k == 1) return ans;
        int pre[][][] = new int[N][M - k + 1][k];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M - k + 1; j++) {
                int t = j, winKid = 0;
                int winK[] = new int[k];
                while (t < j + k) {
                    winK[winKid++] = grid[i][t];
                    t++;
                }
                pre[i][j] = winK;
            }
        }
        int row = 0;
        while (row < N - k + 1) {
            int col = 0;
            while (col < M - k + 1) {
                final int currentCol = col;
                List<Integer> list = IntStream.range(row, row + k)
                        .mapToObj(i -> pre[i][currentCol])          // 获取第 i 行的窗口数组
                        .flatMapToInt(Arrays::stream)      // 将每个数组展开为 IntStream
                        .boxed()
                        .distinct()                             // 去重
                        .sorted()                               // 升序排序
                        .collect(Collectors.toList());

                int minDiff = Integer.MAX_VALUE;
                for (int i = 1; i < list.size(); i++) {
                    minDiff = Math.min(minDiff, list.get(i) - list.get(i - 1));
                    if (minDiff == 1) break; // 遇到1可提前终止
                }
                ans[row][col] = minDiff == Integer.MAX_VALUE ? 0 : minDiff;
                col++;
            }
            row++;
        }

        return ans;
    }

}
