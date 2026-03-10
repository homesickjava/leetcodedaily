package j202311;

public class Class2258 {


    /**
     * 0 表示草地。
     * 1 表示着火的格子。
     * 2 表示一座墙，你跟火都不能通过这个格子。
     * @param args
     */
    public static void main(String[] args) {


    }

    public static int maximumMinutes(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        return 0;
    }

    static int[][] dir = new int[][]{{0, 1}, {0, -1}, {1,0}, {-1, 0}};
    static int maxPerson = -1;
    static int []person = new int[]{0, 0};

    public static int process1(int [][] grid, int []person, int steps) {
        int x = person[0], y = person[1];
        if (grid[x][y] == 1) maxPerson = Math.max(maxPerson, -1);
        else if (grid[x][y] == 2) maxPerson = Math.max(steps, -1);
        else {
            for (int i = 0; i < dir.length; i++) {
                int k = x + dir[i][0], q = y + dir[i][1];
                if (k >= 0 && k < grid.length && q >= 0 && q < grid[0].length) {
                    process2(grid, steps);
                    process1(grid, new int[]{k, q}, steps + 1);
                }
            }
        }
        return 0;
    }

    public static int process2(int [][] grid, int steps) {
        int n = grid.length;
        int m = grid[0].length;
        for (int t = 0; t < n; t++) {
            for (int r = 0; r < m; r++) {
                if (grid[t][r] == 1) {
                    for (int i = 0; i < dir.length; i++) {
                        int k = t + dir[i][0], q = r + dir[i][1];
                        if (k >= 0 && k < grid.length && q >= 0 && q < grid[0].length) {
                            grid[k][q] = 1;
                        }
                    }
                }
            }
        }
        ++steps;
        process1(grid, person, steps);
        return 0;
    }

}
