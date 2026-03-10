package oct;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class Class505 {

    public static void main(String[] args) {
        int [][]maze = new int[][]{{0,0,1,0,0},{0,0,0,0,0},{0,0,0,1,0},{1,1,0,1,1},{0,0,0,0,0}};
        int []start = new int[]{0,4};
        int []dest = new int[]{4,4};
        System.out.println(shortestDistance(maze, start, dest));
    }

    private static int MAX_STEP = 100000;

    public static int shortestDistance(int[][] maze, int[] start, int[] destination) {
        if (maze == null || maze.length == 0) {
            return -1;
        }
        //base case，如果dest点四个方向都是0，直接返回-1
        int endx = destination[0];
        int endy = destination[1];
        if (endx > 0 && endx < maze.length && endy > 0 && endy < maze[0].length) {
            //边界范围之内，如果四个方向都是0，球停不住，返回-1
            if (maze[endx - 1][endy] == 0 && maze[endx + 1][endy] == 0 &&
                    maze[endx][endy - 1] == 0 && maze[endx][endy + 1] == 0) {
                return -1;
            }
        } else {
            return -1;  //超出边界
        }
        //steps：点A到maze所有点的距离
        int [][]steps = new int[maze.length][maze[0].length];
        //初始化steps的值
        for (int[] step : steps) {
            Arrays.fill(step, MAX_STEP);
        }
        //开始点的坐标
        int stax = start[0];
        int stay = start[1];
        //开始点-开始点：距离：0
        steps[stax][stay] = 0;
        int x[] = new int[]{-1, 1, 0, 0};
        int y[] = new int[]{0,  0, 1, -1};
        boolean pass[][] = new boolean[maze.length][maze[0].length];
        process3(maze, start, steps, x, y, 0, pass);
        return steps[destination[0]][destination[1]] == MAX_STEP ? -1 : steps[destination[0]][destination[1]];
    }

    public static void process1(int [][]maze, int[] start, int steps[][], int x[], int y[]) {
        for (int i = 0; i < 4; i++) {
            int newx = start[0] + x[i];
            int newy = start[1] + y[i];
            if (newx >= 0 && newx < maze.length && newy >= 0 && newy < maze[0].length) { //合法范围
                if (maze[newx][newy] != 1) { // 不是墙
                    if ((steps[newx][newy] != MAX_STEP &&  //之前已经走过了,
                            steps[start[0]][start[1]] + 1 < steps[newx][newy]) || //并且获得一个更优的解，更新为这个更优的解
                            steps[newx][newy] == MAX_STEP) {  // 之前没走过，更新为当前值
                        steps[newx][newy] = steps[start[0]][start[1]] + 1;
                        process1(maze, new int[]{newx, newy}, steps, x, y);
                    }
                }
            }
        }
    }


    public static void process2(int [][]maze, int[] start, int steps[][], int x[], int y[], int xi) {
        int newx = start[0] + x[xi];
        int newy = start[1] + y[xi];
        if (newx >= 0 && newx < maze.length && newy >= 0 && newy < maze[0].length) { //合法范围
            if (maze[newx][newy] != 1) { // 不是墙
                if ((steps[newx][newy] != MAX_STEP &&  //之前已经走过了,
                        steps[start[0]][start[1]] + 1 < steps[newx][newy]) || //并且获得一个更优的解，更新为这个更优的解
                        steps[newx][newy] == MAX_STEP) {  // 之前没走过，更新为当前值
                    steps[newx][newy] = steps[start[0]][start[1]] + 1;
                    process2(maze, new int[]{newx, newy}, steps, x, y, xi); //继续执行该方向上的操作
                }
                process2(maze, new int[]{newx, newy}, steps, x, y, ++xi % 4); //同一个方向已无可操作，换个方向
            } else { //如果是墙，回退，换个方向
                process2(maze, start, steps, x, y, ++xi % 4);
            }
        } else { //如果超出边界范围，回退，换个方向
            process2(maze, start, steps, x, y, ++xi % 4);
        }
    }



    public static void process3(int [][]maze, int[] start, int steps[][], int x[], int y[], int xi, boolean [][]pass) {
        int newx = start[0] + x[xi];
        int newy = start[1] + y[xi];
        if (newx >= 0 && newx < maze.length && newy >= 0 && newy < maze[0].length) { //合法范围
            if (maze[newx][newy] != 1) { // 不是墙
                if ((steps[newx][newy] != MAX_STEP &&  //之前已经走过了,
                        steps[start[0]][start[1]] + 1 < steps[newx][newy]) || //并且获得一个更优的解，更新为这个更优的解
                        steps[newx][newy] == MAX_STEP) {  // 之前没走过，更新为当前值
                    steps[newx][newy] = steps[start[0]][start[1]] + 1;
                    process3(maze, new int[]{newx, newy}, steps, x, y, xi % 4, pass); //继续执行该方向上的操作
                    pass[newx][newy] = true;
                }
                if (pass[newx][newy]) { // 如果走过且更新过了，换个方向
                    process3(maze, new int[]{newx, newy}, steps, x, y, ++xi % 4, pass); //同一个方向已无可操作，换个方向
                }
            } else { //如果是墙，回退，换个方向
                pass[start[0]][start[1]] = true;
                process3(maze, start, steps, x, y, ++xi % 4, pass);
            }
        } else { //如果超出边界范围，回退，换个方向
            pass[start[0]][start[1]] = true;
            process3(maze, start, steps, x, y, ++xi % 4, pass);
        }
    }
}

