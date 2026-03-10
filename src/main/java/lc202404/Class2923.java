package lc202404;

public class Class2923 {

    public static void main(String[] args) {

    }

    public static int findChampion(int[][] grid) {
        int n = grid.length;
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    if (grid[i][j] == 1) {
                        arr[i]++;
                    } else {
                        arr[j]++;
                    }
                }
            }
        }
        int max = 0, ans = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
                ans = i;
            }
        }
        return ans;
    }

}
