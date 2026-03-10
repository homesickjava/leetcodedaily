package lc2026.lc202603;

public class Class1536 {
    public static void main(String[] args) {
        int [][]grid = {{0,0,1},{1,1,0},{1,0,0}};
        System.out.println(minSwaps(grid));
    }

    public static int minSwaps(int[][] grid) {
        int N = grid.length;
        int swap = 0;
        int[] mostRight = new int[N];
        for (int i = 0; i < N; i++) {
            int mright = -1;
            for (int j = N - 1; j >= 0; j--) {
                if (grid[i][j] == 1) {
                    mright = j;
                    break;
                }
            }
            mostRight[i] = mright;
        }
        for (int i = 0; i < N; i++) {
            int j = i;
            while (j < N && mostRight[j] > i) {
                j++;
            }
            if (j == N) return -1;
            while (j > i) {
                int t = mostRight[j];
                mostRight[j] = mostRight[j - 1];
                mostRight[j - 1] = t;
                swap++;
                j--;
            }
        }
        return swap;
    }

}
