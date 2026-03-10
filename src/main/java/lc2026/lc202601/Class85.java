package lc2026.lc202601;

public class Class85 {

    public static void main(String[] args) {

    }

    public static int maximalRectangle(char[][] matrix) {
        int M = matrix.length, N = matrix[0].length;
        boolean[][] visited = new boolean[M][N];
        int max = 0, s = 0;
        int i = 0, j = 0;
        while (i < M && j < N) {
            if (matrix[i][j] == '1') {
                s = 1;
                int k = i, m = j;
                while (k < M && matrix[k][j] == '1') {

                }
            }
        }
        return max;
    }
}
