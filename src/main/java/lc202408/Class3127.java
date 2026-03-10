package lc202408;

public class Class3127 {

    public static void main(String[] args) {
        char grid[][] = new char[][]{{'B','W','B'},{'W','B','W'},{'B','W','B'}};
        System.out.println(canMakeSquare(grid));
    }

    public static boolean canMakeSquare(char[][] grid) {
        int N = grid.length;
        int M = grid[0].length;
        int [][]dir = new int[][]{{0, 0}, {0, 1}, {1, 0}, {1, 1}};
        for (int i = 0; i + 1 < N; i++) {
            for (int j = 0; j + 1 < M; j++) {
                int t = 0;
                for (int k = 0; k < dir.length; k++) {
                    int x = i + dir[k][0];
                    int y = j + dir[k][1];
                    if (x < N && y < M) {
                        if (grid[x][y] == 'B') t++;
                    }
                }
                if (t <= 1 || t >= 3) return true;
            }
        }
        return false;
    }


}
