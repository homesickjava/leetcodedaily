package lc2026.lc202603;

import java.util.*;

public class Class1582 {

    public static void main(String[] args) {
        int [][]mat = {{1,0,0},{0,0,1},{1,0,0}};
        System.out.println(numSpecial(mat));
    }

    public static int numSpecial(int[][] mat) {
        int N = mat.length, M = mat[0].length;
        int []row = new int[N];
        int []col = new int[M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (mat[i][j] == 1) {
                    row[i]++;
                    col[j]++;
                }
            }
        }
        int res = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (mat[i][j] == 1 && row[i] == 1 && col[j] == 1) {
                    res++;
                }
            }
        }
        return res;
    }
}
